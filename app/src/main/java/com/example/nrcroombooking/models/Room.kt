package com.example.nrcroombooking.models

data class Room(
    val id: String,
    val name: String,
    val type: RoomType,
    val capacity: Int,
    val building: String,
    val floor: Int,
    val facilities: List<String>,
    val status: RoomStatus,
    val imageUrl: String
)