package tech.truverion.id.rec

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Rect
import android.os.Bundle
import android.os.SystemClock
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.graphics.Color
import java.util.Locale
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bio.idsdk.IDSDK
import io.fotoapparat.Fotoapparat
import io.fotoapparat.selector.back
import io.fotoapparat.view.CameraView
import org.json.JSONException
import org.json.JSONObject

class CameraActivityKt : AppCompatActivity() {
    private lateinit var cameraView: CameraView
    private lateinit var guide: FaceView
    private lateinit var hint: TextView
    private lateinit var badge: TextView
    private val handler = Handler(Looper.getMainLooper())
    private val expireBadge = Runnable { setDocumentBadge("") }
    private var camera: Fotoapparat? = null
    private var resumed = false
    private var resultOpened = false
    @Volatile private var session = 0

    private val permission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startCamera() else hint.setText(R.string.id_camera_permission_denied)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camera_kt)
        findViewById<View>(R.id.btnBack).setOnClickListener {
            stopCamera()
            finish()
        }
        cameraView = findViewById(R.id.preview)
        guide = findViewById(R.id.faceView)
        hint = findViewById(R.id.id_camera_status)
        badge = findViewById(R.id.id_document_badge)
        if (!hasCameraPermission() && savedInstanceState == null) {
            permission.launch(Manifest.permission.CAMERA)
        }
    }

    override fun onResume() {
        super.onResume()
        resumed = true
        resultOpened = false
        if (hasCameraPermission()) startCamera() else hint.setText(R.string.id_camera_permission_denied)
    }

    override fun onPause() {
        resumed = false
        stopCamera()
        super.onPause()
    }

    private fun hasCameraPermission() =
        ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED

    private fun startCamera() {
        if (!resumed || camera != null || !hasCameraPermission()) return
        val currentSession = ++session
        var nextScanAt = 0L
        hint.contentDescription = null
        hint.setText(R.string.id_camera_hint)
        camera = Fotoapparat.with(this)
            .into(cameraView)
            .lensPosition(back())
            .previewResolution {
                minByOrNull { kotlin.math.abs(it.width - 1280) + kotlin.math.abs(it.height - 720) }
            }
            .cameraErrorCallback { error ->
                Log.w("IDCamera", "Camera could not be opened", error)
                showScanError(currentSession, R.string.id_camera_unavailable)
            }
            .frameProcessor { frame ->
                val now = SystemClock.elapsedRealtime()
                if (session != currentSession || now < nextScanAt) return@frameProcessor
                nextScanAt = now + 300L
                try {
                    val bitmap = IDSDK.yuv2Bitmap(frame.image, frame.size.width, frame.size.height, 6)
                        ?: return@frameProcessor
                    val rawResult = try {
                        IDSDK.idcardRecognition(bitmap)
                    } finally {
                        bitmap.recycle()
                    }
                    val result = rawResult?.let {
                        try { JSONObject(it) } catch (_: JSONException) { null }
                    }
                    val bounds = result?.optJSONObject("Position")?.let {
                        Rect(it.optInt("x1"), it.optInt("y1"), it.optInt("x2"), it.optInt("y2"))
                    }?.takeUnless { it.isEmpty }
                    val name = result?.optString("Document Name", "Unknown")?.trim()
                    val knownName = name?.takeUnless { it.isBlank() || it.equals("Unknown", ignoreCase = true) }
                    val ready = result != null && bounds != null && result.optInt("Quality") > 86 &&
                        (knownName != null || result.has("MRZ"))
                    runOnUiThread {
                        if (session != currentSession || isFinishing || resultOpened) return@runOnUiThread
                        val flag = countryFlag(result?.optString("Issuing State Code").orEmpty())
                        handler.removeCallbacks(expireBadge)
                        if (bounds != null && knownName != null && flag.isNotEmpty()) {
                            setDocumentBadge("$flag  $knownName")
                            handler.postDelayed(expireBadge, 1000)
                        } else {
                            setDocumentBadge("")
                        }
                        if (ready && rawResult != null) {
                            showReadProgress(rawResult)
                        } else if (bounds != null) {
                            hint.text = "Hold steady. Reading ID details…"
                        } else {
                            hint.setText(R.string.id_camera_hint)
                        }
                    }
                } catch (error: RuntimeException) {
                    Log.w("IDCamera", "Document scan failed", error)
                    showScanError(currentSession, R.string.id_camera_scan_error)
                }
            }
            .build()
            .also { it.start() }
    }

    private fun setDocumentBadge(label: String) {
        if (badge.text.toString() != label) badge.text = label
        guide.setRecognized(label.isNotEmpty())
    }

    private fun showReadProgress(result: String) {
        resultOpened = true
        val confirmationSession = ++session
        handler.removeCallbacks(expireBadge)
        guide.setRecognized(true)
        val message = "ID read. Wait a moment."
        for (second in 0..3) {
            handler.postDelayed({
                if (session != confirmationSession || !resumed || isFinishing) return@postDelayed
                if (second == 3) {
                    ResultActivity.resultString = result
                    startActivity(Intent(this, ResultActivity::class.java))
                } else {
                    val text = SpannableString("$message . .")
                    text.setSpan(ForegroundColorSpan(Color.TRANSPARENT),
                        message.length + second * 2, text.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                    hint.text = text
                    hint.contentDescription = message
                }
            }, second * 1000L)
        }
    }

    private fun countryFlag(issuer: String): String {
        val countryCode = issuer.trim().uppercase(Locale.ROOT)
        val region = when (countryCode) {
            "D" -> "DE"
            else -> countryCodes[countryCode] ?: countryCode
        }
        return if (region in isoRegions) {
            region.map { String(Character.toChars(0x1F1E6 + (it - 'A'))) }.joinToString("")
        } else ""
    }

    private fun showScanError(currentSession: Int, message: Int) {
        runOnUiThread {
            if (session != currentSession || isFinishing || resultOpened) return@runOnUiThread
            stopCamera()
            hint.setText(message)
        }
    }

    private fun stopCamera() {
        session++
        camera?.stop()
        camera = null
        handler.removeCallbacksAndMessages(null)
        setDocumentBadge("")
    }
    private companion object {
        val isoRegions = Locale.getISOCountries().toSet()
        val countryCodes = """
            ABWAW AFGAF AGOAO AIAAI ALAAX ALBAL ANDAD AREAE ARGAR ARMAM ASMAS ATAAQ ATFTF ATGAG AUSAU AUTAT
            AZEAZ BDIBI BELBE BENBJ BESBQ BFABF BGDBD BGRBG BHRBH BHSBS BIHBA BLMBL BLRBY BLZBZ BMUBM BOLBO
            BRABR BRBBB BRNBN BTNBT BVTBV BWABW CAFCF CANCA CCKCC CHECH CHLCL CHNCN CIVCI CMRCM CODCD COGCG
            COKCK COLCO COMKM CPVCV CRICR CUBCU CUWCW CXRCX CYMKY CYPCY CZECZ DEUDE DJIDJ DMADM DNKDK DOMDO
            DZADZ ECUEC EGYEG ERIER ESHEH ESPES ESTEE ETHET FINFI FJIFJ FLKFK FRAFR FROFO FSMFM GABGA GBRGB
            GEOGE GGYGG GHAGH GIBGI GINGN GLPGP GMBGM GNBGW GNQGQ GRCGR GRDGD GRLGL GTMGT GUFGF GUMGU GUYGY
            HKGHK HMDHM HNDHN HRVHR HTIHT HUNHU IDNID IMNIM INDIN IOTIO IRLIE IRNIR IRQIQ ISLIS ISRIL ITAIT
            JAMJM JEYJE JORJO JPNJP KAZKZ KENKE KGZKG KHMKH KIRKI KNAKN KORKR KWTKW LAOLA LBNLB LBRLR LBYLY
            LCALC LIELI LKALK LSOLS LTULT LUXLU LVALV MACMO MAFMF MARMA MCOMC MDAMD MDGMG MDVMV MEXMX MHLMH
            MKDMK MLIML MLTMT MMRMM MNEME MNGMN MNPMP MOZMZ MRTMR MSRMS MTQMQ MUSMU MWIMW MYSMY MYTYT NAMNA
            NCLNC NERNE NFKNF NGANG NICNI NIUNU NLDNL NORNO NPLNP NRUNR NZLNZ OMNOM PAKPK PANPA PCNPN PERPE
            PHLPH PLWPW PNGPG POLPL PRIPR PRKKP PRTPT PRYPY PSEPS PYFPF QATQA REURE ROURO RUSRU RWARW SAUSA
            SDNSD SENSN SGPSG SGSGS SHNSH SJMSJ SLBSB SLESL SLVSV SMRSM SOMSO SPMPM SRBRS SSDSS STPST SURSR
            SVKSK SVNSI SWESE SWZSZ SXMSX SYCSC SYRSY TCATC TCDTD TGOTG THATH TJKTJ TKLTK TKMTM TLSTL TONTO
            TTOTT TUNTN TURTR TUVTV TWNTW TZATZ UGAUG UKRUA UMIUM URYUY USAUS UZBUZ VATVA VCTVC VENVE VGBVG
            VIRVI VNMVN VUTVU WLFWF WSMWS YEMYE ZAFZA ZMBZM ZWEZW
        """.trim().split(Regex("\\s+")).associate { it.take(3) to it.takeLast(2) }
    }
}
