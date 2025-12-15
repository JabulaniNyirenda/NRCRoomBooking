package com.example.nrcroombooking.models

import java.util.Date

data class Booking(
    val id: String = "",
    val roomId: String = "",
    val roomName: String = "",
    val bookingDate: String = "",
    val date: Date = Date(), // For compatibility with existing code
    val startTime: String = "",
    val endTime: String = "",
    val purpose: String = "",
    val notes: String = "",
    val status: BookingStatus = BookingStatus.PENDING,
    val studentId: String = "",
    val studentName: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

