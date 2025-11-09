package com.prog.DoctorApp.model

// Doctor data model with fields chosen to match app requirements.
data class Doctor(
    val id: Int,
    val name: String,
    val specialty: String,
    val photoRes: Int,
    val bio: String,
    val experienceYears: Int,
    val qualifications: String,
    val clinic: String,
    val fee: String,
    val phone: String,
    val email: String,
    val rating: Float,
    val reviews: Int
)
