package com.prog.DoctorApp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FirstPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first_page)

        val videoView: VideoView = findViewById(R.id.videoView)

        try {
            // Safe lookup for raw resource named "videoview". If it doesn't exist, skip splash.
            val rawId = R.raw.videoview
                //resources.getIdentifier("videoview", "raw", packageName)
            if (rawId != 0) {
                val videoUri = Uri.parse("android.resource://${packageName}/$rawId")
                videoView.setVideoURI(videoUri)

                videoView.setOnCompletionListener {
                    val intent = Intent(this, LoginPage::class.java)
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    finish()
                }

                videoView.start()
            } else {
                // If video resource not present, immediately go to login (keeps app runnable without adding media files).
                startActivity(Intent(this, LoginPage::class.java))
                finish()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // On unexpected error, navigate to login so app doesn't get stuck.
            startActivity(Intent(this, LoginPage::class.java))
            finish()
        }
    }
}