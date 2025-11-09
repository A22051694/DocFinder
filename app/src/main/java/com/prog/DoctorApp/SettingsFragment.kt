package com.prog.DoctorApp

import android.content.Intent
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.prog.DoctorApp.R

class SettingsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        val logoutBtn = view.findViewById<Button>(R.id.btnLogout)
        logoutBtn.setOnClickListener {
            // clear login flag and return to LoginPage
            val prefs = requireActivity().getSharedPreferences("login_prefs", Context.MODE_PRIVATE)
            prefs.edit().putBoolean("logged_in", false).apply()
            val intent = Intent(requireContext(), LoginPage::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        // Delete booking records button
        val deleteBtn = view.findViewById<Button>(R.id.btndb)
        deleteBtn.setOnClickListener {
            // confirm then clear
            val ctx = requireContext()
            androidx.appcompat.app.AlertDialog.Builder(ctx)
                .setTitle("Delete all bookings?")
                .setMessage("This will remove all saved booking records. Continue?")
                .setPositiveButton("Yes") { _, _ ->
                    com.prog.DoctorApp.model.BookingStore.clearAll(ctx)
                    android.widget.Toast.makeText(ctx, "All bookings deleted", android.widget.Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }

        // Track Medical History -> open BookingsFragment
        val statusBtn = view.findViewById<Button>(R.id.btnstatus)
        statusBtn.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, com.prog.DoctorApp.BookingsFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
