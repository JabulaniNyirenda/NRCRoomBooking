package com.example.nrcroombooking

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nrcroombooking.databinding.ActivityMainBinding
import com.example.nrcroombooking.fragments.BookingFormFragment
import com.example.nrcroombooking.fragments.DashboardFragment.DashboardFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up bottom navigation listener
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    // Load Dashboard Fragment
                    val dashboardFragment = DashboardFragment()
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, dashboardFragment)
                        .commit()
                    true
                }
                R.id.nav_rooms -> {
                    // Load Available Rooms Fragment
                    // val availableRoomsFragment = AvailableRoomsFragment()
                    // supportFragmentManager.beginTransaction()
                    //     .replace(R.id.fragment_container, availableRoomsFragment)
                    //     .commit()
                    true
                }
                R.id.nav_new_booking -> {
                    // Load Booking Form Fragment
                    val bookingFormFragment = BookingFormFragment()
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, bookingFormFragment)
                        .addToBackStack(null)
                        .commit()
                    true
                }
                R.id.nav_bookings -> {
                    // Load My Bookings Fragment
                    // val myBookingsFragment = MyBookingsFragment()
                    // supportFragmentManager.beginTransaction()
                    //     .replace(R.id.fragment_container, myBookingsFragment)
                    //     .commit()
                    true
                }
                else -> false
            }
        }

        // Load default fragment
        if (savedInstanceState == null) {
            binding.bottomNavigation.selectedItemId = R.id.nav_dashboard
        }
    }
}

