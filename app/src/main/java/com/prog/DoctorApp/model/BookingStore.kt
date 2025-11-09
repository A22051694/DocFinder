package com.prog.DoctorApp.model

import android.content.Context
import org.json.JSONArray

object BookingStore {
    private const val PREFS = "bookings_prefs"
    private const val KEY = "bookings"

    fun saveBooking(context: Context, booking: Booking) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val arr = JSONArray(prefs.getString(KEY, "[]"))
        // append
        arr.put(booking.toJson())
        prefs.edit().putString(KEY, arr.toString()).apply()
    }

    fun getBookings(context: Context): List<Booking> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY, "[]") ?: "[]"
        val arr = JSONArray(raw)
        val list = mutableListOf<Booking>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            list.add(Booking.fromJson(o))
        }
        // sort by createdAt desc (most recent first)
        return list.sortedByDescending { it.createdAt }
    }

    fun clearAll(context: Context) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY).apply()
    }
}
