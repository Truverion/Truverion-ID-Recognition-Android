package tech.truverion.id.rec

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Rect
import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import android.util.Size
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
        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        cameraView = findViewById(R.id.preview)
        guide = findViewById(R.id.faceView)
        hint = findViewById(R.id.id_camera_status)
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
                    val frameSize = Size(bitmap.width, bitmap.height)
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
                    val name = result?.optString("Document Name", "Unknown")
                    val ready = result != null && bounds != null && result.optInt("Quality") > 86 &&
                        (!name.isNullOrBlank() && name != "Unknown" || result.has("MRZ"))
                    runOnUiThread {
                        if (session != currentSession || isFinishing || resultOpened) return@runOnUiThread
                        guide.setDetection(bounds, frameSize)
                        if (ready && rawResult != null) {
                            resultOpened = true
                            session++
                            ResultActivity.resultString = rawResult
                            startActivity(Intent(this, ResultActivity::class.java))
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
        guide.setDetection(null, null)
    }
}
