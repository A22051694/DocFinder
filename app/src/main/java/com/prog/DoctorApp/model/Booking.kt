package com.prog.DoctorApp.model

data class Booking(
    val id: Long,
    val doctorName: String,
    val dateISO: String,
    val timeSlot: String,
    val notes: String,
    val createdAt: Long
) {
    fun toJson(): org.json.JSONObject {
        val obj = org.json.JSONObject()
        // org.json.JSONObject is used for taking  A modifiable set of name/value mappings. Names are unique, non-null strings. Values may be any mix of JSONObjects  , JSONArrays  , Strings, Booleans, Integers, Longs, Doubles or NULL  . Values may not be null, any type not listed here
        obj.put("id", id)
        obj.put("doctorName", doctorName)
        obj.put("dateISO", dateISO)
        obj.put("timeSlot", timeSlot)
        obj.put("notes", notes)
        obj.put("createdAt", createdAt)
        return obj
    }
    companion object {
        fun fromJson(o: org.json.JSONObject): Booking {
            return Booking(
                id = o.optLong("id", System.currentTimeMillis()),
                doctorName = o.optString("doctorName", "Doctor"),
                dateISO = o.optString("dateISO", ""),
                timeSlot = o.optString("timeSlot", ""),
                notes = o.optString("notes", ""),
                createdAt = o.optLong("createdAt", System.currentTimeMillis())
            )
        }
    }
}
