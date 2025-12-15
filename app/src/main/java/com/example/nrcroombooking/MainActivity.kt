package com.example.nrcroombooking

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.nrcroombooking.databinding.ActivityMainBinding
import com.example.nrcroombooking.fragments.AvailableRoomsFragment
import com.example.nrcroombooking.fragments.BookingFormFragment
import com.example.nrcroombooking.fragments.DashboardFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    replaceFragment(DashboardFragment())
                    true
                }
                R.id.nav_rooms -> {
                    replaceFragment(AvailableRoomsFragment())
                    true
                }
                R.id.nav_new_booking -> {
                    replaceFragment(BookingFormFragment())
                    true
                }
                R.id.nav_bookings -> {
                    // replaceFragment(MyBookingsFragment()) // MyBookingsFragment not found
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            replaceFragment(DashboardFragment())
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }
}