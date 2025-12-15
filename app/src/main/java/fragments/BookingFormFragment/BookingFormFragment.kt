package com.example.nrcroombooking.fragments

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.nrcroombooking.databinding.FragmentBookingFormBinding
import java.util.Calendar

class BookingFormFragment : Fragment() {

    private lateinit var binding: FragmentBookingFormBinding
    private val calendar = Calendar.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBookingFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
    }

    private fun setupListeners() {
        // Date selection
        binding.etBookingDate.setOnClickListener {
            showDatePicker()
        }

        // Start time selection
        binding.etStartTime.setOnClickListener {
            showStartTimePicker()
        }

        // End time selection
        binding.etEndTime.setOnClickListener {
            showEndTimePicker()
        }

        // Submit button
        binding.btnSubmitBooking.setOnClickListener {
            submitBooking()
        }

        // Cancel button
        binding.btnCancelBooking.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun showDatePicker() {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val formattedDate = String.format(
                    "%02d/%02d/%04d",
                    selectedDay,
                    selectedMonth + 1,
                    selectedYear
                )
                binding.etBookingDate.setText(formattedDate)
                calendar.set(selectedYear, selectedMonth, selectedDay)
            },
            year,
            month,
            day
        ).apply {
            datePicker.minDate = System.currentTimeMillis()
        }.show()
    }

    private fun showStartTimePicker() {
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        TimePickerDialog(
            requireContext(),
            { _, selectedHour, selectedMinute ->
                val formattedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
                binding.etStartTime.setText(formattedTime)
                calendar.set(Calendar.HOUR_OF_DAY, selectedHour)
                calendar.set(Calendar.MINUTE, selectedMinute)
            },
            hour,
            minute,
            true
        ).show()
    }

    private fun showEndTimePicker() {
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        TimePickerDialog(
            requireContext(),
            { _, selectedHour, selectedMinute ->
                val formattedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
                binding.etEndTime.setText(formattedTime)
            },
            hour,
            minute,
            true
        ).show()
    }

    private fun submitBooking() {
        val roomId = binding.etRoomId.text.toString().trim()
        val roomName = binding.etRoomName.text.toString().trim()
        val bookingDate = binding.etBookingDate.text.toString().trim()
        val startTime = binding.etStartTime.text.toString().trim()
        val endTime = binding.etEndTime.text.toString().trim()
        val purpose = binding.etPurpose.text.toString().trim()
        val notes = binding.etNotes.text.toString().trim()

        if (!validateForm(roomId, roomName, bookingDate, startTime, endTime, purpose)) {
            return
        }

        // Create booking object
        val booking = mapOf(
            "roomId" to roomId,
            "roomName" to roomName,
            "bookingDate" to bookingDate,
            "startTime" to startTime,
            "endTime" to endTime,
            "purpose" to purpose,
            "notes" to notes,
            "status" to "Pending",
            "createdAt" to System.currentTimeMillis()
        )

        // TODO: Save booking to database or send to backend
        Toast.makeText(
            requireContext(),
            "Booking submitted for $roomName on $bookingDate",
            Toast.LENGTH_SHORT
        ).show()

        // Clear form
        clearForm()
    }

    private fun validateForm(
        roomId: String,
        roomName: String,
        bookingDate: String,
        startTime: String,
        endTime: String,
        purpose: String
    ): Boolean {
        return when {
            roomId.isEmpty() -> {
                binding.tilRoomId.error = "Room ID is required"
                false
            }
            roomName.isEmpty() -> {
                binding.tilRoomName.error = "Room name is required"
                false
            }
            bookingDate.isEmpty() -> {
                binding.tilBookingDate.error = "Booking date is required"
                false
            }
            startTime.isEmpty() -> {
                binding.tilStartTime.error = "Start time is required"
                false
            }
            endTime.isEmpty() -> {
                binding.tilEndTime.error = "End time is required"
                false
            }
            purpose.isEmpty() -> {
                binding.tilPurpose.error = "Purpose is required"
                false
            }
            else -> {
                // Clear any previous errors
                binding.tilRoomId.error = null
                binding.tilRoomName.error = null
                binding.tilBookingDate.error = null
                binding.tilStartTime.error = null
                binding.tilEndTime.error = null
                binding.tilPurpose.error = null
                true
            }
        }
    }

    private fun clearForm() {
        binding.etRoomId.setText("")
        binding.etRoomName.setText("")
        binding.etBookingDate.setText("")
        binding.etStartTime.setText("")
        binding.etEndTime.setText("")
        binding.etPurpose.setText("")
        binding.etNotes.setText("")
    }
}

