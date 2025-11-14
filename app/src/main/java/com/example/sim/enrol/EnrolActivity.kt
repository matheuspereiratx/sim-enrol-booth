package com.example.sim.enrol

import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.facesdk.facerecognitionsdk.capture.FaceCaptureActivity
import com.facesdk.facerecognitionsdk.kit.EnrollOutcome
import com.facesdk.facerecognitionsdk.kit.FaceEngine
import com.facesdk.facerecognitionsdk.kit.FaceGallery

/**
 * Guided capture for a new subscriber. The SDK draws the oval, coaches the person and auto-captures;
 * this class only supplies the review panel and saves the result.
 */
class EnrolActivity : FaceCaptureActivity() {

    override fun resultPanelLayout(): Int = R.layout.panel_enrol

    override fun limits() = Policy.limits

    override fun onCaptureAnalyzed(shown: Boolean, faceCount: Int) {
        if (!shown) return
        val name = findViewById<EditText>(R.id.enrol_name)
        val note = findViewById<EditText>(R.id.enrol_note)
        note.hint = Policy.ID_LABEL

        findViewById<Button>(R.id.enrol_retake).setOnClickListener { retakeCapture() }
        findViewById<Button>(R.id.enrol_save).setOnClickListener {
            val photo = capturedPhoto() ?: return@setOnClickListener
            FaceEngine.worker.execute {
                val gallery = FaceGallery.get(applicationContext)
                val message = when (val o = gallery.enroll(name.text.toString().ifBlank { "Unnamed" }, note.text.toString(), photo, Policy.limits)) {
                    is EnrollOutcome.Enrolled -> "Saved as #${o.record.id}"
                    is EnrollOutcome.Rejected -> "Not saved: ${o.reason}"
                }
                runOnUiThread {
                    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
                    if (message.startsWith("Saved")) finish()
                }
            }
        }
    }
}
