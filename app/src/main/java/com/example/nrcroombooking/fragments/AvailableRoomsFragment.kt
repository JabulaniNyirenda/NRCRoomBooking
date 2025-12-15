package com.example.nrcroombooking.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nrcroombooking.R
import com.example.nrcroombooking.adapters.RoomAdapter
import com.example.nrcroombooking.databinding.FragmentAvailableRoomsBinding
import com.example.nrcroombooking.models.Room
import com.example.nrcroombooking.models.RoomStatus
import com.example.nrcroombooking.models.RoomType
import java.util.*

class AvailableRoomsFragment : Fragment() {

    private var _binding: FragmentAvailableRoomsBinding? = null
    private val binding get() = _binding!!

    private lateinit var roomAdapter: RoomAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAvailableRoomsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadRooms()
        setupFilterButtons()
    }

    private fun setupRecyclerView() {
        roomAdapter = RoomAdapter(
            onBookClick = { room ->
                // Handle booking
                showBookingDialog(room)
            },
            onDetailsClick = { room ->
                // Show room details
                showRoomDetails(room)
            }
        )
        binding.rvRooms.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRooms.adapter = roomAdapter
    }

    private fun loadRooms() {
        val rooms = listOf(
            Room(
                id = "1",
                name = "Lecture Hall A",
                type = RoomType.LECTURE_HALL,
                capacity = 120,
                building = "Main Building",
                floor = 1,
                facilities = listOf("Projector", "Whiteboard", "Sound System"),
                status = RoomStatus.AVAILABLE,
                imageUrl = "https://example.com/room1.jpg"
            ),
            Room(
                id = "2",
                name = "Computer Lab 3",
                type = RoomType.COMPUTER_LAB,
                capacity = 40,
                building = "IT Building",
                floor = 2,
                facilities = listOf("Computers", "Projector", "WiFi"),
                status = RoomStatus.AVAILABLE,
                imageUrl = "https://example.com/room2.jpg"
            ),
            // Add more rooms...
        )
        roomAdapter.submitList(rooms)
        updateStats(rooms)
    }

    private fun updateStats(rooms: List<Room>) {
        val available = rooms.count { it.status == RoomStatus.AVAILABLE }
        val booked = rooms.count { it.status == RoomStatus.BOOKED }

        binding.tvTotalRooms.text = rooms.size.toString()
        binding.tvAvailableCount.text = available.toString()
        binding.tvBookedCount.text = booked.toString()
    }

    private fun setupFilterButtons() {
        binding.btnFilterAll.setOnClickListener { filterRooms(null) }
        binding.btnFilterAvailable.setOnClickListener { filterRooms(RoomStatus.AVAILABLE) }
        binding.btnFilterLabs.setOnClickListener { filterRoomsByType(RoomType.COMPUTER_LAB) }
        binding.btnFilterLecture.setOnClickListener { filterRoomsByType(RoomType.LECTURE_HALL) }
    }

    private fun filterRooms(status: RoomStatus?) {
        // Implement filtering logic
    }

    private fun filterRoomsByType(type: RoomType) {
        // Implement type filtering logic
    }

    private fun showBookingDialog(room: Room) {
        // Implement booking dialog
    }

    private fun showRoomDetails(room: Room) {
        // Implement room details dialog
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}