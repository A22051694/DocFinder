package com.prog.DoctorApp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.prog.DoctorApp.R
import com.prog.DoctorApp.model.Doctor

class DoctorAdapter(
    private val doctors: List<Doctor>,
    private val onItemClick: (Doctor) -> Unit
) : RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder>() {

     class DoctorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.doctorName)
        val specialty: TextView = itemView.findViewById(R.id.doctorSpecialty)
        val image: ImageView = itemView.findViewById(R.id.doctorImage)
        val experience: TextView = itemView.findViewById(R.id.doctorExperience)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_doctor, parent, false)
        return DoctorViewHolder(view)
    }

    override fun getItemCount(): Int = doctors.size

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        val doctor = doctors[position]
        holder.name.text = doctor.name
        holder.specialty.text = doctor.specialty
        holder.image.setImageResource(doctor.photoRes)
        holder.experience.text = "${doctor.experienceYears} yrs"

        holder.itemView.setOnClickListener {
            onItemClick(doctor)
        }
    }
}
