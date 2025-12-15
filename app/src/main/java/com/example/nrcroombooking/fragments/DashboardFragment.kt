package com.example.nrcroombooking.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nrcroombooking.R
import com.example.nrcroombooking.adapters.BookingAdapter
import com.example.nrcroombooking.databinding.FragmentDashboardBinding
import com.example.nrcroombooking.models.Booking
import com.example.nrcroombooking.models.BookingStatus
import java.util.*

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadDashboardData()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter()
        binding.rvRecentBookings.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRecentBookings.adapter = bookingAdapter
    }

    private fun loadDashboardData() {
        // Update stats
        binding.tvAvailableRooms.text = "24"
        binding.tvBookedRooms.text = "16"
        binding.tvMyBookings.text = "3"
        binding.tvStudentName.text = "John Doe"

        // Load recent bookings
        val recentBookings = listOf(
            Booking(
                id = "1",
                roomName = "Lecture Hall A",
                date = Date(),
                startTime = "09:00",
                endTime = "11:00",
                status = BookingStatus.CONFIRMED
            ),
            Booking(
                id = "2",
                roomName = "Computer Lab 3",
                date = Date(),
                startTime = "14:00",
                endTime = "16:00",
                status = BookingStatus.PENDING
            ),
            Booking(
                id = "3",
                roomName = "Study Room 5",
                date = Date(),
                startTime = "10:00",
                endTime = "12:00",
                status = BookingStatus.CONFIRMED
            )
        )
        bookingAdapter.submitList(recentBookings)
    }

    private fun setupClickListeners() {
        // Find Room Card
        binding.findRoomCard.setOnClickListener { v ->
            // Navigate to rooms fragment
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AvailableRoomsFragment())
                .addToBackStack(null)
                .commit()
        }

        // New Booking Card
        binding.newBookingCard.setOnClickListener { v ->
            // Open booking dialog or fragment
            showNewBookingDialog()
        }
    }

    private fun showNewBookingDialog() {
        // Implement booking dialog
        // This would open a dialog or new fragment for creating a booking
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}