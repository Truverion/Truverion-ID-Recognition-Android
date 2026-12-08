package tech.truverion.id.rec

import android.content.ContextWrapper
import android.content.Intent
import android.os.Bundle
import android.content.ActivityNotFoundException
import android.graphics.Color
import android.net.Uri
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bio.idsdk.IDSDK
import org.json.JSONObject
import android.widget.Toast
import java.io.IOException
import java.util.concurrent.Executors
import android.util.Log

class MainActivity : AppCompatActivity() {
    companion object {
        private val scannerExecutor = Executors.newSingleThreadExecutor()
        private val SELECT_PHOTO_REQUEST_CODE = 1
        private val IDCARD_RECOGNITION_REQUEST_CODE = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnAbout).setOnClickListener {
            try {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://docs.truverion.tech")))
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, R.string.id_browser_unavailable, Toast.LENGTH_SHORT).show()
            }
        }

        setScanControls(false, getString(R.string.id_sdk_preparing))
        scannerExecutor.execute {
            val error = initializeSdk()
            runOnUiThread {
                if (isFinishing || isDestroyed) return@runOnUiThread
                setScanControls(error == null, getString(if (error == null) R.string.id_sdk_ready else R.string.id_sdk_inactive))
                if (error != null) {
                    findViewById<TextView>(R.id.id_license_detail).apply {
                        text = error
                        visibility = android.view.View.VISIBLE
                    }
                }
                if (error != null) {
                    findViewById<TextView>(R.id.textWarning).apply {
                        setBackgroundResource(R.drawable.id_status_warning)
                        setTextColor(Color.rgb(255, 222, 170))
                    }
                }
            }
        }

        findViewById<Button>(R.id.btnCamera).setOnClickListener {
            startActivityForResult(Intent(this, CameraActivityKt::class.java), IDCARD_RECOGNITION_REQUEST_CODE)
        }

        findViewById<Button>(R.id.btnGallery).setOnClickListener {
            val intent = Intent()
            intent.setType("image/*")
            intent.setAction(Intent.ACTION_PICK)
            startActivityForResult(Intent.createChooser(intent, "Select Picture"), SELECT_PHOTO_REQUEST_CODE)
        }

    }

    private fun setScanControls(enabled: Boolean, status: String) {
        findViewById<Button>(R.id.btnCamera).isEnabled = enabled
        findViewById<Button>(R.id.btnGallery).isEnabled = enabled
        val license = findViewById<TextView>(R.id.textWarning)
        if (status == getString(R.string.id_photo_processing)) {
            findViewById<TextView>(R.id.id_license_detail).apply {
                text = status
                visibility = android.view.View.VISIBLE
            }
        } else {
            license.text = status
            findViewById<TextView>(R.id.id_license_detail).visibility = android.view.View.GONE
        }
    }

    private fun initializeSdk(): String? = try {
        val license = assets.open("license").bufferedReader().use { it.readText().trim() }
        if (license.isBlank()) {
            "Add your Android ID SDK license to enable scanning."
        } else {
            val activation = IDSDK.setActivation(license)
            if (activation != IDSDK.SDK_SUCCESS) {
                "ID SDK license activation failed (code $activation)."
            } else {
                val initialization = IDSDK.init(ContextWrapper(applicationContext))
                if (initialization == IDSDK.SDK_SUCCESS) null else "ID SDK initialization failed (code $initialization)."
            }
        }
    } catch (_: IOException) {
        "Add your Android ID SDK license to enable scanning."
    } catch (error: RuntimeException) {
        Log.w("IDScanner", "SDK initialization failed", error)
        "Could not initialize the ID SDK."
    } catch (_: LinkageError) {
        "The ID SDK is unavailable on this device."
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != SELECT_PHOTO_REQUEST_CODE || resultCode != RESULT_OK) return
        val uri = data?.data ?: return
        setScanControls(false, getString(R.string.id_photo_processing))
        scannerExecutor.execute {
            var message = "No supported document found."
            val recognized = try {
                val bitmap = Utils.getCorrectlyOrientedImage(this, uri)
                val result = try {
                    IDSDK.idcardRecognition(bitmap)
                } finally {
                    bitmap.recycle()
                }
                result?.takeIf {
                    val name = JSONObject(it).optString("Document Name", "Unknown")
                    name.isNotBlank() && name != "Unknown"
                }
            } catch (error: Exception) {
                Log.w("IDGallery", "Could not scan selected photo", error)
                message = "Could not read that photo."
                null
            }
            runOnUiThread {
                if (isFinishing || isDestroyed) return@runOnUiThread
                setScanControls(true, getString(R.string.id_sdk_ready))
                if (recognized == null) {
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                } else {
                    ResultActivity.resultString = recognized
                    startActivity(Intent(this, ResultActivity::class.java))
                }
            }
        }
    }
}
