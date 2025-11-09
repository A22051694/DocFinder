package com.prog.DoctorApp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.prog.DoctorApp.R
import com.prog.DoctorApp.adapter.DoctorAdapter
import com.prog.DoctorApp.model.Doctor

class DoctorListFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DoctorAdapter

    private val doctors = com.prog.DoctorApp.model.DoctorData.getDoctors()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_doctor_list, container, false)
        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)
        adapter = DoctorAdapter(doctors) { doctor ->
            // Navigate to detail fragment: pass simple fields via Bundle (no Parcelable)
            val fragment = DoctorDetailFragment()
            fragment.arguments = Bundle().apply {
                putInt("id", doctor.id)
                putString("name", doctor.name)
                putString("specialty", doctor.specialty)
                putString("bio", doctor.bio)
                putInt("photoRes", doctor.photoRes)
                putInt("experienceYears", doctor.experienceYears)
                putString("qualifications", doctor.qualifications)
                putString("clinic", doctor.clinic)
                putString("fee", doctor.fee)
                putString("phone", doctor.phone)
                putString("email", doctor.email)
                putFloat("rating", doctor.rating)
                putInt("reviews", doctor.reviews)
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter
        return view
    }
}
