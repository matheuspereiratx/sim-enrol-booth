package com.example.sim.enrol

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.facesdk.facerecognitionsdk.kit.FaceGallery

class MainActivity : AppCompatActivity() {
    private val count by lazy { label() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(
            screen(
                label("SIM activation"),
                label("Enrol a new subscriber with the guided camera."),
                button("Start enrolment") { startActivity(Intent(this, EnrolActivity::class.java)) },
                count,
            )
        )
    }

    override fun onResume() {
        super.onResume()
        Thread { val n = FaceGallery.get(applicationContext).count(); runOnUiThread { count.text = "Enrolled: $n" } }.start()
    }
}
