package com.prog.DoctorApp.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.EditText
import android.content.Context
import androidx.fragment.app.Fragment
import com.prog.DoctorApp.R
import com.prog.DoctorApp.model.Doctor
import com.prog.DoctorApp.BookingActivity
// DoctorCommentCache removed; comments are not cached.

class DoctorDetailFragment : Fragment() {

    private var doctorName: String = ""
    private var doctorSpecialty: String = ""
    private var doctorBio: String = ""
    private var doctorImageRes: Int = R.mipmap.ic_launcher
    private var doctorQualifications: String = ""
    private var doctorClinic: String = ""
    private var doctorFee: String = ""
    private var doctorPhone: String = ""
    private var doctorEmail: String = ""
    // ratings removed per user request
    private var doctorId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val args = requireArguments() ?: throw IllegalArgumentException("Doctor arguments required")
        doctorId = args.getInt("id", -1)
        doctorName = args.getString("name") ?: "Doctor"
        doctorSpecialty = args.getString("specialty") ?: ""
        doctorBio = args.getString("bio") ?: ""
        doctorImageRes = args.getInt("photoRes", R.mipmap.ic_launcher)
        doctorQualifications = args.getString("qualifications") ?: ""
        doctorClinic = args.getString("clinic") ?: ""
        doctorFee = args.getString("fee") ?: ""
        doctorPhone = args.getString("phone") ?: ""
        doctorEmail = args.getString("email") ?: ""

        // rating persistence removed
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_doctor_detail, container, false)
        view.findViewById<TextView>(R.id.doctorNameDetail).text = doctorName
        view.findViewById<TextView>(R.id.doctorSpecialtyDetail).text = doctorSpecialty
        view.findViewById<TextView>(R.id.doctorQualifications).text = doctorQualifications
        view.findViewById<TextView>(R.id.doctorBio).text = doctorBio
        view.findViewById<ImageView>(R.id.doctorImageDetail).setImageResource(doctorImageRes)
    view.findViewById<TextView>(R.id.doctorClinic).text = doctorClinic
    // show a clear label and dynamic value for fee, phone and email
    view.findViewById<TextView>(R.id.doctorFee).text = "Consultation fees: ${doctorFee}"
    view.findViewById<TextView>(R.id.doctorPhone).text = "Phone — ${if (doctorPhone.isNotBlank()) doctorPhone else "Not provided"}"
    view.findViewById<TextView>(R.id.doctorEmail).text = "Email — ${if (doctorEmail.isNotBlank()) doctorEmail else "Not provided"}"

        // no inline comment field here; ReviewFragment handles comments. 

        view.findViewById<Button>(R.id.bookAppointmentButton).setOnClickListener {
            // Start booking flow; pass doctor's name for context
            val intent = Intent(requireContext(), BookingActivity::class.java)
            intent.putExtra("doctor_name", doctorName)
            startActivity(intent)
        }

        // Back button handler (pop fragment)
        val backBtn = view.findViewById<ImageView?>(R.id.backButton)
        backBtn?.setOnClickListener {
            parentFragmentManager.popBackStack()
        }


        // Phone tap -> dial
        view.findViewById<TextView>(R.id.doctorPhone).setOnClickListener {
            val dial = Intent(Intent.ACTION_DIAL)
            dial.data = android.net.Uri.parse("tel:${doctorPhone}")
            startActivity(dial)
        }

        // Email tap -> compose
        view.findViewById<TextView>(R.id.doctorEmail).setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = android.net.Uri.parse("mailto:${doctorEmail}")
            startActivity(emailIntent)
        }

        // No inline Save button — ReviewFragment handles save/cancel and caching
        return view
    }
}
