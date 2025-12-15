# NRC Room Booking Form - Setup Guide

## Overview
This guide explains the new Booking Form feature that has been added to your NRC Room Booking Android application.

## Files Created

### 1. **BookingFormFragment.kt**
**Location:** `app/src/main/java/fragments/BookingFormFragment/BookingFormFragment.kt`

**Purpose:** Main Kotlin Fragment that handles the booking form UI and logic.

**Key Features:**
- Date picker for booking date selection (only future dates allowed)
- Time pickers for start and end times
- Form validation with error handling
- Submit and cancel functionality
- Real-time error messages using Material TextInputLayout

**Main Functions:**
- `setupListeners()` - Sets up click listeners for form fields
- `showDatePicker()` - Opens date picker dialog
- `showStartTimePicker()` - Opens time picker for start time
- `showEndTimePicker()` - Opens time picker for end time
- `submitBooking()` - Validates and submits the booking
- `validateForm()` - Validates all required fields
- `clearForm()` - Clears all form fields after submission

### 2. **fragment_booking_form.xml**
**Location:** `app/src/main/res/layout/fragment_booking_form.xml`

**Purpose:** XML layout file for the booking form UI.

**Form Fields:**
1. **Room ID** - Numeric field for room identifier
2. **Room Name** - Text field for room name
3. **Booking Date** - Date selector (DD/MM/YYYY format)
4. **Start Time** - Time selector (HH:MM format)
5. **End Time** - Time selector (HH:MM format)
6. **Purpose** - Multi-line text for booking purpose
7. **Notes** - Optional multi-line text for additional notes
8. **Buttons** - Cancel and Book Room buttons

**Design Features:**
- Material Design components throughout
- Scrollable layout for different screen sizes
- Color-coded header with app theme (NRC Green)
- Professional card-based layout
- Error messaging support

### 3. **Booking.kt**
**Location:** `app/src/main/java/com/example/nrcroombooking/models/Booking.kt`

**Purpose:** Data model for booking objects.

**Properties:**
```kotlin
data class Booking(
    val id: String = "",
    val roomId: String = "",
    val roomName: String = "",
    val bookingDate: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val purpose: String = "",
    val notes: String = "",
    val status: String = "Pending", // Pending, Confirmed, Cancelled, Completed
    val studentId: String = "",
    val studentName: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

## Integration Steps

### Step 1: Update MainActivity
Add the BookingFormFragment to your MainActivity navigation handling:

```kotlin
binding.bottomNavigation.setOnItemSelectedListener { item ->
    when (item.itemId) {
        R.id.nav_dashboard -> {
            // Load DashboardFragment
            true
        }
        R.id.nav_rooms -> {
            // Load AvailableRoomsFragment
            true
        }
        R.id.nav_new_booking -> {
            // Load BookingFormFragment
            val fragment = BookingFormFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
            true
        }
        R.id.nav_bookings -> {
            // Load BookingsFragment
            true
        }
        else -> false
    }
}
```

### Step 2: Handle Booking Submission
The `submitBooking()` function in BookingFormFragment creates a booking object. You need to:

1. **Save to Database** - Implement Room database or Firebase
2. **Send to Backend** - Use Retrofit or HTTP client
3. **Update UI** - Show success/error messages

Replace the TODO comment in `submitBooking()` with your implementation:

```kotlin
// TODO: Save booking to database or send to backend
// Example with Firebase:
FirebaseDatabase.getInstance().reference
    .child("bookings")
    .push()
    .setValue(booking)
    .addOnSuccessListener {
        Toast.makeText(context, "Booking created successfully!", Toast.LENGTH_SHORT).show()
        clearForm()
    }
```

### Step 3: Update MainActivity Code
If you don't have it already, find your MainActivity and make sure it handles navigation to BookingFormFragment.

## Form Validation

The form validates the following:
- ✅ Room ID - Required, numeric
- ✅ Room Name - Required, text
- ✅ Booking Date - Required, future dates only
- ✅ Start Time - Required, HH:MM format
- ✅ End Time - Required, HH:MM format
- ✅ Purpose - Required, descriptive text
- ⚠️ Notes - Optional, for additional information

## Date and Time Handling

### Date Picker
- Only allows future dates (uses `minDate = System.currentTimeMillis()`)
- Returns date in DD/MM/YYYY format
- Example: "25/12/2025"

### Time Picker
- 24-hour format (HH:MM)
- Example: "14:30" for 2:30 PM
- Allows any time within a 24-hour period

## Styling and Colors

The form uses Material Design components with your app's color scheme:
- **Primary Color:** `@color/nrc_green` (Header background)
- **Background:** `@color/background`
- **Surface:** `@color/surface` (Card backgrounds and text)

## Testing the Form

1. **Open the app** and navigate to "New Booking" in the bottom navigation
2. **Fill in all required fields:**
   - Room ID: 101
   - Room Name: Lab A1
   - Booking Date: Select a future date
   - Start Time: 10:00
   - End Time: 11:30
   - Purpose: Class Session
3. **Click "Book Room"** to submit (currently shows toast message)
4. **Test validation** by trying to submit with empty fields

## Future Enhancements

1. **Database Integration** - Store bookings in local SQLite or Firebase
2. **Backend API** - Send bookings to server for approval workflow
3. **Notifications** - Notify users of booking confirmation/rejection
4. **Room Availability Check** - Real-time check for room conflicts
5. **User Profile Integration** - Auto-fill student ID and name
6. **Booking History** - View past and upcoming bookings
7. **Modification/Cancellation** - Edit or cancel existing bookings
8. **Email Confirmation** - Send confirmation emails
9. **PDF Generation** - Generate booking receipts
10. **Analytics** - Track booking trends and room usage

## Dependencies

The booking form uses these existing dependencies (no new dependencies needed):
- Material Design Components (com.google.android.material)
- AndroidX Fragment (androidx.fragment:fragment-ktx)
- AndroidX Core KTX (androidx.core:core-ktx)

## Notes

- The form automatically prevents selecting past dates
- All input fields show clear error messages on validation failure
- The layout is scrollable to accommodate all screen sizes
- Data persistence and backend integration need to be implemented separately
- Consider adding room availability checking before allowing booking

## Support

For issues or questions:
1. Check the error logs in Android Studio
2. Verify all files are created in correct directories
3. Ensure Material Design library is properly included
4. Clean and rebuild the project if you encounter compilation errors

---
**Last Updated:** December 15, 2025
**Version:** 1.0

