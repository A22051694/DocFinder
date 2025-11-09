package com.prog.DoctorApp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.prog.DoctorApp.adapter.DoctorAdapter
import com.prog.DoctorApp.model.Doctor
import com.prog.DoctorApp.model.DoctorData

class SearchActivity : AppCompatActivity() {

    private lateinit var adapter: DoctorAdapter
    private var allDoctors: List<Doctor> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        allDoctors = DoctorData.getDoctors()

        val recycler = findViewById<RecyclerView>(R.id.searchRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = DoctorAdapter(allDoctors) { doctor ->
            // Return selected doctor id to MainActivity which will open details
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("open_doctor_id", doctor.id)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }
        recycler.adapter = adapter

        val searchEdit = findViewById<EditText>(R.id.searchEdit)
        val cancelBtn = findViewById<Button>(R.id.cancelSearch)
        val backBtn = findViewById<ImageButton>(R.id.searchBack)

        // show keyboard
        searchEdit.requestFocus()
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(searchEdit, InputMethodManager.SHOW_IMPLICIT)

        searchEdit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val q = s?.toString()?.trim() ?: ""
                filter(q)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        cancelBtn.setOnClickListener {
            finish()
        }

        backBtn.setOnClickListener {
            finish()
        }
    }

    private fun filter(query: String) {
        if (query.isEmpty()) {
            adapter = DoctorAdapter(allDoctors) { doctor ->
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("open_doctor_id", doctor.id)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                startActivity(intent)
                finish()
            }
        } else {
            val filtered = allDoctors.filter {
                it.name.contains(query, ignoreCase = true) || it.specialty.contains(query, ignoreCase = true)
            }
            adapter = DoctorAdapter(filtered) { doctor ->
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("open_doctor_id", doctor.id)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                startActivity(intent)
                finish()
            }
        }
        findViewById<RecyclerView>(R.id.searchRecycler).adapter = adapter
    }
}
