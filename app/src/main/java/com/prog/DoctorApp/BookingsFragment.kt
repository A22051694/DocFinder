package com.prog.DoctorApp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.Toast
import android.content.Context
import androidx.fragment.app.Fragment
import com.prog.DoctorApp.R

class BookingsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_bookings, container, false)
        // Load persisted bookings and show them
        val container = view.findViewById<LinearLayout>(R.id.bookingsList)
        val bookings = com.prog.DoctorApp.model.BookingStore.getBookings(requireContext())
        container.removeAllViews()
        if (bookings.isEmpty()) {
            val tv = TextView(requireContext())
            tv.text = "No bookings yet"
            tv.textSize = 16f
            tv.gravity = Gravity.CENTER
            container.addView(tv)
        } else {
            for (b in bookings) {
                val item = LinearLayout(requireContext())
                item.orientation = LinearLayout.VERTICAL
                item.setPadding(12,12,12,12)

                val title = TextView(requireContext())
                title.text = "${b.doctorName} — ${b.dateISO} at ${b.timeSlot}"
                title.setTypeface(null, android.graphics.Typeface.BOLD)

                val notes = TextView(requireContext())
                notes.text = if (b.notes.isNotBlank()) "Notes: ${b.notes}" else ""

                item.addView(title)
                if (notes.text.isNotEmpty()) item.addView(notes)

                container.addView(item)
                // divider
                val divider = View(requireContext())
                divider.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 1)
                divider.setBackgroundColor(0x22000000)
                container.addView(divider)
            }
        }
        return view
    }
}
