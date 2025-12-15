# Booking Form - Quick Reference

## 📍 File Locations

| File | Path | Purpose |
|------|------|---------|
| BookingFormFragment.kt | `app/src/main/java/fragments/BookingFormFragment/` | Main booking form logic |
| fragment_booking_form.xml | `app/src/main/res/layout/` | Booking form UI layout |
| Booking.kt | `app/src/main/java/com/example/nrcroombooking/models/` | Booking data model |
| bottom_navigation_menu.xml | `app/src/main/res/menu/` | Navigation menu (UPDATED) |

## 🔧 Implementation Checklist

- [ ] Files created (4 main files + 3 documentation files)
- [ ] Navigation menu updated with "New Booking" item
- [ ] Review BookingFormFragment.kt for data handling
- [ ] Update MainActivity.kt with BookingFormFragment navigation
- [ ] Implement data persistence in submitBooking() method
- [ ] Test form with sample data
- [ ] Connect to backend/database
- [ ] Add booking confirmation logic
- [ ] Test validation with empty fields
- [ ] Test date picker (future dates only)

## 📱 Form Fields Reference

```
FIELD           TYPE              VALIDATION            FORMAT
─────────────────────────────────────────────────────────────────
Room ID         Number            Required              Any positive number
Room Name       Text              Required              Any text (50 chars)
Booking Date    Date Picker       Required, Future Only DD/MM/YYYY
Start Time      Time Picker       Required              HH:MM (24-hour)
End Time        Time Picker       Required              HH:MM (24-hour)
Purpose         Text Area         Required              Any text (500 chars)
Notes           Text Area         Optional              Any text (500 chars)
```

## 🎨 UI Components Used

```kotlin
// Layout Containers
ScrollView              - Scrollable content
LinearLayout            - Vertical layout
MaterialCardView        - Card containers

// Input Fields
TextInputLayout         - Field containers with error support
TextInputEditText       - Input fields

// Dialogs
DatePickerDialog        - Date selection
TimePickerDialog        - Time selection

// Buttons
MaterialButton          - Submit & Cancel buttons
```

## 💻 Code Snippets for Integration

### Import BookingFormFragment in MainActivity
```kotlin
import com.example.nrcroombooking.fragments.BookingFormFragment
```

### Add to Navigation Handler
```kotlin
R.id.nav_new_booking -> {
    val bookingFormFragment = BookingFormFragment()
    supportFragmentManager.beginTransaction()
        .replace(R.id.fragment_container, bookingFormFragment)
        .addToBackStack(null)
        .commit()
    true
}
```

### Save Booking (Example with Mock)
```kotlin
private fun submitBooking() {
    // ... validation code ...
    
    val booking = Booking(
        id = UUID.randomUUID().toString(),
        roomId = roomId,
        roomName = roomName,
        bookingDate = bookingDate,
        startTime = startTime,
        endTime = endTime,
        purpose = purpose,
        notes = notes,
        status = "Pending"
    )
    
    // TODO: Save to database or send to backend
    saveToDatabase(booking)  // Implement this
}
```

## 🧪 Testing Scenarios

### Test 1: Valid Submission
```
Room ID: 101
Room Name: Lab A1
Date: 25/12/2025
Start: 10:00
End: 11:30
Purpose: Database Class
Result: Should show success toast
```

### Test 2: Empty Fields
```
Leave all fields empty
Click "Book Room"
Result: Should show validation errors on each field
```

### Test 3: Date Picker
```
Click on Booking Date field
Result: Should open date picker, block past dates
```

### Test 4: Time Picker
```
Click on Start/End Time fields
Result: Should open 24-hour time picker
```

## ⚙️ Configuration

### Colors (from your theme)
```xml
@color/nrc_green      - Primary color (header)
@color/surface        - Card/text color
@color/background     - Page background
```

### Dimensions
```xml
16dp padding on page
12dp spacing between buttons
20dp padding in cards
```

## 🐛 Debugging Tips

**Issue:** Fragment not showing
- Check MainActivity navigation code
- Verify fragment_container exists in activity_main.xml
- Check import statements

**Issue:** Date picker shows past dates
- This is intentional - only shows future dates
- Minimum date set to System.currentTimeMillis()

**Issue:** Form submission does nothing
- The TODO section in submitBooking() needs implementation
- Currently just shows a toast message
- Add database/API call there

**Issue:** Validation errors not showing
- Make sure TextInputLayout elements are used
- Check layout XML for correct IDs

## 📱 Screen Size Support

- **Portrait:** Fully supported (scrollable)
- **Landscape:** Fully supported (scrollable)
- **Small devices:** Scrollable content
- **Large devices:** All fields visible on one screen

## 🔐 Data Security Notes

- No sensitive data should be stored in the booking object
- Always validate on server-side as well
- Sanitize user input before sending to backend
- Use HTTPS for API calls
- Consider adding authentication checks

## 🚀 Performance Tips

- Consider lazy loading for large forms
- Cache date/time selections if needed
- Use ViewModel for state preservation
- Implement loading states for backend calls

## 📞 Support References

**Material Design Components:** 
- https://material.io/develop/android

**Android Fragment Documentation:**
- https://developer.android.com/guide/fragments

**Date/Time Pickers:**
- https://developer.android.com/reference/android/app/DatePickerDialog
- https://developer.android.com/reference/android/app/TimePickerDialog

---

**Last Updated:** December 15, 2025

