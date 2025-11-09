package com.prog.DoctorApp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.prog.DoctorApp.ui.DoctorListFragment
import androidx.fragment.app.Fragment
import android.view.View

import com.prog.DoctorApp.BookingsFragment
import com.prog.DoctorApp.SettingsFragment
import android.content.Intent
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // set toolbar as support action bar if present
        try {
            val tb = findViewById<androidx.appcompat.widget.Toolbar>(R.id.topToolbar)
            setSupportActionBar(tb)
            val searchBtn = findViewById<ImageButton>(R.id.searchButton)
            searchBtn.setOnClickListener {
                val i = Intent(this, SearchActivity::class.java)
                startActivity(i)
                // add a short fade transition when opening the full-screen search
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            }
        } catch (_: Exception) {}
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Load initial fragment (DoctorList) when activity first created.
        if (savedInstanceState == null) {
            // If launched with an intent to open a doctor, handle below; otherwise load list
            val openId = intent?.getIntExtra("open_doctor_id", -1) ?: -1
            if (openId != -1) {
                // find doctor data and open detail fragment
                val doc = com.prog.DoctorApp.model.DoctorData.getDoctors().firstOrNull { it.id == openId }
                if (doc != null) {
                    val fragment = com.prog.DoctorApp.ui.DoctorDetailFragment()
                    fragment.arguments = android.os.Bundle().apply {
                        putInt("id", doc.id)
                        putString("name", doc.name)
                        putString("specialty", doc.specialty)
                        putString("bio", doc.bio)
                        putInt("photoRes", doc.photoRes)
                        putInt("experienceYears", doc.experienceYears)
                        putString("qualifications", doc.qualifications)
                        putString("clinic", doc.clinic)
                        putString("fee", doc.fee)
                        putString("phone", doc.phone)
                        putString("email", doc.email)
                        putFloat("rating", doc.rating)
                        putInt("reviews", doc.reviews)
                    }
                    selectFragment(fragment)
                } else {
                    selectFragment(DoctorListFragment())
                }
            } else {
                selectFragment(DoctorListFragment())
            }
        }

        // Bottom navigation wiring
        findViewById<View>(R.id.nav_home).setOnClickListener { selectFragment(DoctorListFragment()) }
        findViewById<View>(R.id.nav_bookings).setOnClickListener { selectFragment(BookingsFragment()) }
        findViewById<View>(R.id.nav_settings).setOnClickListener { selectFragment(SettingsFragment()) }
    }

    private fun selectFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}