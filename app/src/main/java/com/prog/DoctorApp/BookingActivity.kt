package com.prog.DoctorApp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.app.DatePickerDialog
import android.widget.TextView
import android.widget.Spinner
import android.widget.ImageView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class BookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        val doctorName = intent.getStringExtra("doctor_name") ?: "Doctor"
        findViewById<TextView>(R.id.bookingDoctorName).text = "Booking for: $doctorName"

    val dateDisplay = findViewById<TextView>(R.id.dateDisplay)
    val timeSpinner = findViewById<Spinner>(R.id.timeSpinner)
    val confirmBtn = findViewById<Button>(R.id.confirmBookingButton)

        // Populate spinner with defined clinical slots: 9AM-12PM and 1PM-5PM
        val slots = listOf(
            "09:00 AM",
            "10:00 AM",
            "11:00 AM",
            "12:00 PM",
            "02:00 PM",
            "03:00 PM",
            "04:00 PM",
            "05:00 PM"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, slots)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        timeSpinner.adapter = adapter

        // Prepare min/max dates for the DatePickerDialog
        val cal = Calendar.getInstance()
        val minMillis = cal.timeInMillis
        cal.add(Calendar.DAY_OF_YEAR, 30)
        val maxMillis = cal.timeInMillis

        // hold current selected date (defaults to today)
        val selCal = Calendar.getInstance()
        fun updateDateDisplay() {
            val y = selCal.get(Calendar.YEAR)
            val m = selCal.get(Calendar.MONTH) + 1
            val d = selCal.get(Calendar.DAY_OF_MONTH)
            dateDisplay.text = String.format("%04d-%02d-%02d", y, m, d)
        }
        updateDateDisplay()

        dateDisplay.setOnClickListener {
            val y = selCal.get(Calendar.YEAR)
            val mo = selCal.get(Calendar.MONTH)
            val d = selCal.get(Calendar.DAY_OF_MONTH)
            val dlg = DatePickerDialog(this, { _, yy, mm, dd ->
                selCal.set(Calendar.YEAR, yy)
                selCal.set(Calendar.MONTH, mm)
                selCal.set(Calendar.DAY_OF_MONTH, dd)
                updateDateDisplay()
            }, y, mo, d)
            // enforce min/max
            dlg.datePicker.minDate = minMillis
            dlg.datePicker.maxDate = maxMillis
            dlg.show()
        }

        confirmBtn.setOnClickListener {
            val slot = timeSpinner.selectedItem.toString()
            val notes = findViewById<android.widget.EditText>(R.id.bookingNotes).text.toString().trim()

            val year = selCal.get(Calendar.YEAR)
            val month = selCal.get(Calendar.MONTH) + 1
            val day = selCal.get(Calendar.DAY_OF_MONTH)
            val dateStr = String.format("%04d-%02d-%02d", year, month, day)

            // create booking and persist as JSON via BookingStore
            val booking = com.prog.DoctorApp.model.Booking(
                id = System.currentTimeMillis(),
                doctorName = doctorName,
                dateISO = dateStr,
                timeSlot = slot,
                notes = notes,
                createdAt = System.currentTimeMillis()
            )
            com.prog.DoctorApp.model.BookingStore.saveBooking(this, booking)

            Toast.makeText(this, "Appointment saved: $dateStr at $slot", Toast.LENGTH_LONG).show()
            finish()
        }

        // Back icon in top bar
        val back = findViewById<ImageView>(R.id.bookingBack)
        back.setOnClickListener { finish() }
    }
}
