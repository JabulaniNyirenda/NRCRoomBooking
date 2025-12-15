package com.nrc.roombooking.models

import java.util.Date

data class Room(
    val id: String,
    val name: String,
    val type: RoomType,
    val capacity: Int,
    val building: String,
    val floor: Int,
    val facilities: List<String>,
    val status: RoomStatus,
    val bookedUntil: Date? = null,
    val imageUrl: String? = null
)

enum class RoomType {
    LECTURE_HALL,
    LABORATORY,
    MEETING_ROOM,
    STUDY_ROOM,
    COMPUTER_LAB
}

enum class RoomStatus {
    AVAILABLE,
    BOOKED,
    MAINTENANCE,
    RESERVED
}