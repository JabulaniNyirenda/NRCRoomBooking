# NRC Room Booking - Architecture Overview

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         MainActivity                             │
│  - Manages fragment navigation                                   │
│  - Controls bottom navigation menu                               │
│  - Hosts fragment_container                                      │
└──────────────────────┬──────────────────────────────────────────┘
                       │
                       ├─ DashboardFragment (Dashboard)
                       ├─ AvailableRoomsFragment (Rooms)
                       ├─ BookingFormFragment (NEW - New Booking)
                       └─ MyBookingsFragment (My Bookings)
                       
                       
┌─────────────────────────────────────────────────────────────────┐
│                    BookingFormFragment                           │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │ Functions:                                                 │ │
│  │ - setupListeners()        │ Set up click listeners        │ │
│  │ - showDatePicker()        │ Open date picker dialog      │ │
│  │ - showStartTimePicker()   │ Open start time picker       │ │
│  │ - showEndTimePicker()     │ Open end time picker        │ │
│  │ - submitBooking()         │ Validate & submit booking    │ │
│  │ - validateForm()          │ Validate all fields          │ │
│  │ - clearForm()             │ Clear form after submit      │ │
│  └────────────────────────────────────────────────────────────┘ │
└──────────────────────┬──────────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────────┐
│               fragment_booking_form.xml                          │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │ Layout Structure:                                          │ │
│  │  - ScrollView (outer container)                           │ │
│  │    └─ LinearLayout (vertical)                             │ │
│  │       ├─ MaterialCardView (Header)                        │ │
│  │       └─ MaterialCardView (Form)                          │ │
│  │          ├─ Room ID (TextInputLayout)                    │ │
│  │          ├─ Room Name (TextInputLayout)                  │ │
│  │          ├─ Booking Date (TextInputLayout)               │ │
│  │          ├─ Start Time (TextInputLayout)                 │ │
│  │          ├─ End Time (TextInputLayout)                   │ │
│  │          ├─ Purpose (TextInputLayout)                    │ │
│  │          ├─ Notes (TextInputLayout)                      │ │
│  │          └─ Buttons (Cancel | Book Room)                 │ │
│  └────────────────────────────────────────────────────────────┘ │
└──────────────────────┬──────────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────────┐
│                     Booking.kt (Data Model)                      │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │ data class Booking {                                       │ │
│  │   - id: String                                            │ │
│  │   - roomId: String                                        │ │
│  │   - roomName: String                                      │ │
│  │   - bookingDate: String (DD/MM/YYYY)                      │ │
│  │   - startTime: String (HH:MM)                             │ │
│  │   - endTime: String (HH:MM)                               │ │
│  │   - purpose: String                                       │ │
│  │   - notes: String (optional)                              │ │
│  │   - status: String (Pending/Confirmed/Cancelled)          │ │
│  │   - studentId: String                                     │ │
│  │   - studentName: String                                   │ │
│  │   - createdAt: Long                                       │ │
│  │   - updatedAt: Long                                       │ │
│  │ }                                                          │ │
│  └────────────────────────────────────────────────────────────┘ │
└──────────────────────┬──────────────────────────────────────────┘
                       │
                       ▼
        ┌──────────────────────────────┐
        │   Backend/Database Layer      │
        │  (Implementation Required)    │
        │                              │
        │ • Firebase Realtime DB       │
        │ • REST API                   │
        │ • SQLite Local Database      │
        │ • Other Storage              │
        │                              │
        └──────────────────────────────┘
```

## Data Flow Diagram

```
User Input
    │
    ▼
┌──────────────────┐
│ Form Fields      │
│ (7 fields)       │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│ Validation       │
│ Check            │
└────────┬─────────┘
         │
    ┌────┴────┐
    │          │
    ▼          ▼
 VALID     INVALID
    │          │
    │          ▼
    │      ┌──────────────┐
    │      │ Show Error   │
    │      │ Messages     │
    │      └──────────────┘
    │
    ▼
┌──────────────────┐
│ Create Booking   │
│ Object           │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│ submitBooking()  │
│ (TODO: Implement)│
└────────┬─────────┘
         │
         ▼
    ┌────────────────┐
    │  Save/Send to: │
    │ • Firebase DB  │
    │ • Backend API  │
    │ • SQLite       │
    └────────────────┘
         │
         ▼
┌──────────────────┐
│ Show Success     │
│ Message          │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│ Clear Form       │
│ & Exit           │
└──────────────────┘
```

## Component Interaction

```
┌─────────────────────────────────────────────────────────────┐
│                    BookingFormFragment                       │
│                                                             │
│  onCreate/onCreateView                                      │
│       │                                                     │
│       └─→ Inflate Layout (fragment_booking_form.xml)       │
│            │                                                │
│            └─→ Initialize ViewBinding                      │
│                 │                                           │
│                 └─→ onViewCreated()                         │
│                      │                                      │
│                      └─→ setupListeners()                  │
│                           │                                │
│          ┌────────────────┼────────────────┐              │
│          ▼                ▼                ▼               │
│    Date Field      Time Fields        Buttons             │
│    Click Listener  Click Listeners     Click Listeners    │
│          │                ▼                ▼              │
│          │         showStartTimePicker()  submitBooking() │
│          │         showEndTimePicker()    clearForm()     │
│          ▼                                                 │
│    showDatePicker()                                        │
│          │                                                 │
│          └─→ DatePickerDialog                             │
│              │                                             │
│              └─→ Return formatted date                     │
│                  │                                         │
│                  └─→ Update EditText                       │
│                      │                                     │
│                      └─→ Update Calendar instance          │
│                                                            │
└─────────────────────────────────────────────────────────────┘
```

## Fragment Navigation Flow

```
MainActivityNavigationMenu
    │
    ├─ Dashboard (nav_dashboard)
    │   └─ DashboardFragment
    │
    ├─ Rooms (nav_rooms)
    │   └─ AvailableRoomsFragment
    │
    ├─ NEW: New Booking (nav_new_booking) ✨
    │   └─ BookingFormFragment
    │       │
    │       ├─ Form Submission
    │       │   └─ submitBooking()
    │       │       └─ TODO: Save booking
    │       │
    │       └─ Cancel/Back
    │           └─ Pop from back stack
    │
    └─ My Bookings (nav_bookings)
        └─ MyBookingsFragment
```

## Class Relationships

```
┌──────────────────┐
│  Fragment        │
│  (Android)       │
└────────┬─────────┘
         │
         │ extends
         │
┌────────▼──────────────────┐
│ BookingFormFragment        │
│                           │
│ Properties:               │
│ - binding                 │
│ - calendar                │
│                           │
│ Methods:                  │
│ - onCreateView()          │
│ - onViewCreated()         │
│ - setupListeners()        │
│ - showDatePicker()        │
│ - showStartTimePicker()   │
│ - showEndTimePicker()     │
│ - submitBooking()         │
│ - validateForm()          │
│ - clearForm()             │
└────────┬──────────────────┘
         │
         │ uses
         │
         └──→ ┌────────────────────┐
              │ Booking (Data Model)│
              │                    │
              │ Properties:        │
              │ - id              │
              │ - roomId          │
              │ - bookingDate     │
              │ - startTime       │
              │ - endTime         │
              │ - purpose         │
              │ - notes           │
              │ - status          │
              │ - timestamps      │
              └────────────────────┘
```

## Validation Rules

```
┌─────────────────────────────────────────────────────────┐
│          Form Field Validation Rules                     │
└─────────────────────────────────────────────────────────┘

Field: Room ID
├─ Required: Yes ✓
├─ Type: Number
└─ Length: Any positive number

Field: Room Name
├─ Required: Yes ✓
├─ Type: Text
└─ Length: Max 50 characters

Field: Booking Date
├─ Required: Yes ✓
├─ Type: Date (DD/MM/YYYY)
├─ Constraint: Must be in future
└─ Min Date: Today + 1 day

Field: Start Time
├─ Required: Yes ✓
├─ Type: Time (HH:MM)
└─ Format: 24-hour format

Field: End Time
├─ Required: Yes ✓
├─ Type: Time (HH:MM)
├─ Format: 24-hour format
└─ Logic: Should be > Start Time (optional check)

Field: Purpose
├─ Required: Yes ✓
├─ Type: Text
└─ Length: Max 500 characters

Field: Notes
├─ Required: No ✗
├─ Type: Text
└─ Length: Max 500 characters
```

## Error Handling Flow

```
Submit Form
    │
    ▼
Validate All Fields
    │
    ├─ Room ID Empty?
    │   └─ Set Error: "Room ID is required"
    │
    ├─ Room Name Empty?
    │   └─ Set Error: "Room name is required"
    │
    ├─ Booking Date Empty?
    │   └─ Set Error: "Booking date is required"
    │
    ├─ Start Time Empty?
    │   └─ Set Error: "Start time is required"
    │
    ├─ End Time Empty?
    │   └─ Set Error: "End time is required"
    │
    ├─ Purpose Empty?
    │   └─ Set Error: "Purpose is required"
    │
    └─ All Valid?
        ├─ YES → Clear all errors → Create Booking → Submit
        └─ NO → Display errors on fields
```

---

**Architecture Version:** 1.0
**Last Updated:** December 15, 2025

