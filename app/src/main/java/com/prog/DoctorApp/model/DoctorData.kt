package com.prog.DoctorApp.model

import com.prog.DoctorApp.R

object DoctorData {
    fun getDoctors(): List<Doctor> = listOf(
        Doctor(1, "Dr. Arjun Sharma", "Cardiologist", R.mipmap.ic_launcher,
            "Experienced cardiologist focusing on preventive care in Delhi.", 10, "MBBS, MD (Cardiology)", "Apollo Hospital, Sarita Vihar, Delhi", "₹1500", "+919876543210", "arjun.sharma@example.com", 4.5f, 120),
        Doctor(2, "Dr. Priya Singh", "Dermatologist", R.mipmap.ic_launcher,
            "Skin specialist with expertise in cosmetic dermatology.", 8, "MBBS, MD (Dermatology)", "Fortis Hospital, Bannerghatta Road, Bangalore", "₹1200", "+919876543211", "priya.singh@example.com", 4.2f, 98),
        Doctor(3, "Dr. Rohan Gupta", "Pediatrician", R.mipmap.ic_launcher,
            "Child health specialist with a gentle approach.", 12, "MBBS, MD (Pediatrics)", "Manipal Hospital, Old Airport Road, Bangalore", "₹1000", "+919876543212", "rohan.gupta@example.com", 4.7f, 210),
        Doctor(4, "Dr. Ananya Reddy", "ENT Specialist", R.mipmap.ic_launcher,
            "Expert in ENT surgeries and hearing disorders.", 15, "MBBS, MS (ENT)", "Medanta - The Medicity, Gurgaon", "₹1800", "+919876543213", "ananya.reddy@example.com", 4.1f, 67),
        Doctor(5, "Dr. Vikram Patel", "Orthopedic", R.mipmap.ic_launcher,
            "Joint replacement and sports injuries specialist.", 9, "MBBS, MS (Orthopedics)", "Lilavati Hospital, Bandra, Mumbai", "₹2000", "+919876543214", "vikram.patel@example.com", 4.3f, 89),
        Doctor(6, "Dr. Rahul Patel", "Neurologist", R.mipmap.ic_launcher,
            "Treating disorders of the nervous system.", 11, "MBBS, MD (Neurology)", "AIIMS, New Delhi", "₹500", "+919876543215", "rahul.patel@example.com", 4.6f, 134),
        Doctor(7, "Dr. Sneha Verma", "Ob/Gyn", R.mipmap.ic_launcher,
            "Women's health and maternity specialist.", 7, "MBBS, MD (Obstetrics & Gyn)", "Cloudnine Hospital, Jayanagar, Bangalore", "₹1300", "+919876543216", "sneha.verma@example.com", 4.4f, 102),
        Doctor(8, "Dr. Alok Mishra", "General Physician", R.mipmap.ic_launcher,
            "Primary care physician for all ages.", 6, "MBBS", "Max Healthcare, Saket, Delhi", "₹800", "+919876543217", "alok.mishra@example.com", 4.0f, 77),
        Doctor(9, "Dr. Fatima Khan", "Endocrinologist", R.mipmap.ic_launcher,
            "Diabetes and hormonal disorders specialist.", 13, "MBBS, MD (Endocrinology)", "Kokilaben Hospital, Andheri, Mumbai", "₹1600", "+919876543218", "fatima.khan@example.com", 4.8f, 150),
        Doctor(10, "Dr. Sameer Joshi", "Psychiatrist", R.mipmap.ic_launcher,
            "Mental health, counseling, and therapy.", 14, "MBBS, MD (Psychiatry)", "NIMHANS, Bangalore", "₹700", "+919876543219", "sameer.joshi@example.com", 4.2f, 88)
        // Add up to 15 entries similarly as needed.
    )
}
