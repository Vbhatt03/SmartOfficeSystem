# Sample CLI Interaction & Demonstration

## System Startup

```
╔════════════════════════════════════════════╗
║   SMART OFFICE MANAGEMENT SYSTEM v1.0      ║
║   (OOP Project - Java Implementation)       ║
╚════════════════════════════════════════════╝

┌────────────────── LOGIN MENU ──────────────┐
│ 1. Login                                   │
│ 2. Exit                                    │
└────────────────────────────────────────────┘
Choose option: 1
```

---

## Scenario 1: Employee Device Control

```
Enter User ID: EMP001
Enter Password: emp123

✓ Login successful! Welcome, john (EMPLOYEE)

┌────────────── MAIN MENU [EMPLOYEE] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 1

┌────────── DEVICE CONTROL ──────────┐
│ Available Devices:                 │
│ 1. Conference Room Light (DEV001)  │
│ 2. Conference Room AC (DEV002)     │
│ 3. Conference Room Projector (DEV003)
│ 4. Conference Room Blind (DEV004)  │
│ 5. Office Light (DEV005)           │
│ 6. Office AC (DEV006)              │
│ 7. Office Blind (DEV007)           │
└────────────────────────────────────┘
Select device (number): 5

[Office Light] Commands: ON, OFF, BRIGHTNESS 0-100
Enter command: BRIGHTNESS 75

✓ Office Light updated
   [DEV005] Office Light - Status: ON, Power: 11.25 W, Brightness: 75%

┌────────────── MAIN MENU [EMPLOYEE] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 5

┌────────── ENERGY REPORT ──────────┐
│ Device Energy Usage:               │
│ Conference Room Light: 0.00 W      │
│ Conference Room AC: 0.00 W         │
│ Conference Room Projector: 0.00 W  │
│ Conference Room Blind: 0.00 W      │
│ Office Light: 11.25 W             │
│ Office AC: 0.00 W                 │
│ Office Blind: 0.00 W              │
│ TOTAL: 11.25 W                    │
└────────────────────────────────────┘
```

---

## Scenario 2: Room Booking (Employee)

```
┌────────────── MAIN MENU [EMPLOYEE] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 3

┌────────── BOOK ROOM ──────────┐
│ 1. Conference Room A (Occupied: No)
│ 2. Meeting Room B (Occupied: No) │
└───────────────────────────────┘
Select room (number): 2

✓ Room booked successfully!
   [BK_1731015623456] Room 'Meeting Room B' booked by john 
   from 2025-11-08T15:47:28.542 to 2025-11-08T16:47:28.542 (Status: CONFIRMED)

┌─────── ROOM STATUS ──────┐
│ [ROOM001] Conference Room A (ConferenceRoom) 
│ - Capacity: 10, Occupied: false, Devices: 4
│ [ROOM002] Meeting Room B (MeetingRoom)
│ - Capacity: 6, Occupied: true, Devices: 3
│   Bookings:
│   - [BK_1731015623456] Room 'Meeting Room B' 
│     booked by john from 2025-11-08T15:47:28.542 
│     to 2025-11-08T16:47:28.542 (Status: CONFIRMED)
└───────────────────────────┘
```

---

## Scenario 3: Attendance Check-in/out

```
┌────────────── MAIN MENU [EMPLOYEE] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 4

┌────── ATTENDANCE ──────┐
│ 1. Check-in (RFID)     │
│ 2. Check-in (Facial)   │
│ 3. Check-out (RFID)    │
│ 4. Check-out (Facial)  │
└────────────────────────┘
Choose option: 1

✓ Checked in via RFID

┌────────────── MAIN MENU [EMPLOYEE] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 8

✓ Logged out successfully
```

---

## Scenario 4: Manager Device Control & Reports

```
Enter User ID: MGR001
Enter Password: manager123

✓ Login successful! Welcome, manager (MANAGER)

┌────────────── MAIN MENU [MANAGER] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 6. Generate Reports                        │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 1

┌────────── DEVICE CONTROL ──────────┐
│ Available Devices:                 │
│ 1. Conference Room Light (DEV001)  │
│ 2. Conference Room AC (DEV002)     │
│ ...                                │
└────────────────────────────────────┘
Select device (number): 2

[Conference Room AC] Commands: TEMPERATURE 16-30
Enter command: TEMPERATURE 22

✓ Conference Room AC updated
   [DEV002] Conference Room AC - Status: ON, Power: 500.00 W, Temperature: 22°C

┌────────────── MAIN MENU [MANAGER] ──────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 6. Generate Reports                        │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 6

┌───────── GENERATE REPORTS ─────────┐
│ 1. Daily Attendance Report          │
│ 2. Weekly Attendance Report         │
│ 3. Monthly Attendance Report        │
└─────────────────────────────────────┘
Choose report type: 1

✓ Daily report generated: attendance_report_2025-11-08.txt

```

---

## Scenario 5: Admin Full Control

```
Enter User ID: ADM001
Enter Password: admin123

✓ Login successful! Welcome, admin (ADMIN)

┌────────────── MAIN MENU [ADMIN] ────────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 6. Generate Reports                        │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 7

┌────────── DEVICE STATUS ──────────┐
│ [DEV001] Conference Room Light - Status: OFF, Power: 0.00 W, Brightness: 0%
│ [DEV002] Conference Room AC - Status: ON, Power: 500.00 W, Temperature: 22°C
│ [DEV003] Conference Room Projector - Status: OFF, Power: 0.00 W, Input: HDMI, Lamp: STANDBY
│ [DEV004] Conference Room Blind - Status: OFF, Power: 0.00 W, Position: 50% (Partial)
│ [DEV005] Office Light - Status: ON, Power: 11.25 W, Brightness: 75%
│ [DEV006] Office AC - Status: OFF, Power: 0.00 W, Temperature: 22°C
│ [DEV007] Office Blind - Status: OFF, Power: 0.00 W, Position: 50% (Partial)
└────────────────────────────────────┘

┌────────────── MAIN MENU [ADMIN] ────────────┐
│ 1. Device Control                          │
│ 2. View Room Status                        │
│ 3. Book Meeting Room                       │
│ 4. Check-in/out (Attendance)               │
│ 5. View Energy Report                      │
│ 6. Generate Reports                        │
│ 7. View Device Status                      │
│ 8. Logout                                  │
└────────────────────────────────────────────┘
Choose option: 2

┌─────── ROOM STATUS ──────┐
│ [ROOM001] Conference Room A (ConferenceRoom) 
│ - Capacity: 10, Occupied: false, Devices: 4
│ [ROOM002] Meeting Room B (MeetingRoom)
│ - Capacity: 6, Occupied: true, Devices: 3
│   Bookings:
│   - [BK_1731015623456] Room 'Meeting Room B' 
│     booked by john from 2025-11-08T15:47:28.542 
│     to 2025-11-08T16:47:28.542 (Status: CONFIRMED)
└───────────────────────────┘
```

---

## Generated Output Files

### activity_log.txt (Sample Content)

```
[2025-11-08 10:30:45] System initialized with 3 users, 7 devices, 2 rooms
[2025-11-08 10:31:12] User admin logged in successfully
[2025-11-08 10:31:45] User admin logged out
[2025-11-08 10:32:01] User john logged in successfully
[2025-11-08 10:32:15] User john controlled device: DEV005
[2025-11-08 10:32:30] Device Control error: Brightness set to 75%
[2025-11-08 10:33:01] Room booked by john: ROOM002
[2025-11-08 10:33:45] Employee john checked in via RFID
[2025-11-08 10:35:12] Daily report generated by manager
[2025-11-08 10:35:30] User john logged out
```

### attendance_report_2025-11-08.txt (Sample Content)

```
=== DAILY ATTENDANCE REPORT ===
Date: 2025-11-08
=====================================================

Employee ID: EMP001
[10:33:45] john - CHECK-IN via RFID (EMP001)
[10:35:12] john - CHECK-OUT via RFID (EMP001)
-----

Employee ID: EMP002
[09:15:30] jane - CHECK-IN via Facial (EMP002)
-----

Report generated: 2025-11-08 10:35:50
```

### attendance_weekly_2025-11-08.txt (Sample Content)

```
=== WEEKLY ATTENDANCE REPORT ===
Starting: 2025-11-08
Days included: 5
=====================================================

Day: Monday
Day: Tuesday
Day: Wednesday
Day: Thursday
Day: Friday

Employee: EMP001 - Records: 2
Employee: EMP002 - Records: 1

Report generated: 2025-11-08 10:36:15
```

### attendance_monthly_2025_11.txt (Sample Content)

```
=== MONTHLY ATTENDANCE REPORT ===
Month: 11/2025
=====================================================

Total attendance records: 3
Total employees: 2

Details:

Employee: EMP001
  Check-ins: 1, Check-outs: 1

Employee: EMP002
  Check-ins: 1, Check-outs: 0

Report generated: 2025-11-08 10:36:45
```

---

## Test Scenarios Demonstrating OOP Concepts

### Test 1: Authorization & Exception Handling
**Expected Behavior**: Unauthorized user attempt should throw exception
```
Input: User attempts to control security device as Employee
Output: 
  ✗ Login failed: You don't have permission to control SecurityCamera
  [ERROR] You don't have permission to control SecurityCamera
  (Logged to activity_log.txt)
```

### Test 2: Overloaded Methods
**Expected Behavior**: Multiple method signatures work
```
turnOn()              → Device turns on with default reason
turnOn("Manual")      → Device turns on with custom reason
isAvailable()         → Check if room is free (boolean)
isAvailable(t1, t2)   → Check if room free during time period
```

### Test 3: Varargs Implementation
**Expected Behavior**: Variable number of arguments accepted
```
getEnergyUsage()              → Returns current power
getEnergyUsage("1hr")         → Returns 1 hour energy usage
getEnergyUsage("1hr", "2hr")  → Returns 2 hour energy usage
calculateAveragePower(10, 20, 30) → Returns 20
```

### Test 4: Wrapper Classes
**Expected Behavior**: Double and Integer wrappers used explicitly
```
Double cost = EnergyCalculator.calculateEnergyCost(500, 2, 0.15)
  → Returns: 0.15 (Double wrapper object)
Integer avg = EnergyCalculator.calculateAveragePower(100, 200, 300)
  → Returns: 200 (Integer wrapper object)
```

### Test 5: File I/O & Logging
**Expected Behavior**: All actions logged to files
```
1. activity_log.txt created and updated with every action
2. attendance_report_*.txt generated on demand
3. File I/O errors handled with try-catch
```

### Test 6: Nested Classes
**Expected Behavior**: Room.Booking nested class accessible
```
Room room = new Room("R1", "Meeting Room", "MeetingRoom", 6);
Room.Booking booking = room.bookRoom(user, startTime, endTime);
booking.cancel();  // Access nested class methods
booking.getRoom(); // Access outer class from nested class
```

---

## Command-Line Input Examples

```
# Login as Employee
Enter User ID: EMP001
Enter Password: emp123

# Control Light
Select device (number): 1
[Office Light] Commands: ON, OFF, BRIGHTNESS 0-100
Enter command: BRIGHTNESS 85

# Control AC
Select device (number): 2
[Conference Room AC] Commands: TEMPERATURE 16-30
Enter command: TEMPERATURE 20

# Control Projector
Select device (number): 3
[Conference Room Projector] Commands: LAMP true/false, INPUT HDMI/WiFi
Enter command: LAMP true

# Control Blind
Select device (number): 4
[Conference Room Blind] Commands: POSITION 0-100, OPEN, CLOSE
Enter command: OPEN

# Book Room
Select room (number): 2

# Attendance
Choose option: 1  # Check-in RFID

# Generate Report
Choose report type: 1  # Daily

# Logout
Choose option: 8  # Logout
```

---

## Error Handling Examples

### Unauthorized Access Attempt
```
User: Employee tries to control AC (restricted to managers)
Output: [ERROR] Insufficient permissions!
Log: Device control error for employee
```

### Room Not Available
```
User: Tries to book room already booked at that time
Output: [ERROR] Room is not available for the requested time slot
Log: Room booking failed exception
```

### Invalid Input
```
User: Enters non-numeric selection
Output: [ERROR] Invalid input: NumberFormatException
Log: Invalid input attempt logged
```

### File I/O Error
```
System: Attempts to write to read-only log file
Output: [ERROR] Failed to generate report: IOException
Log: I/O operation failed
```

---

## Performance Metrics (Simulated)

```
System Initialization:
  ├─ Users created: 3 (Admin, Manager, 2 Employees)
  ├─ Devices initialized: 7 smart devices
  ├─ Rooms configured: 2 rooms with device assignments
  ├─ Attendance system initialized
  └─ Total initialization time: ~100ms

Device Control Operation:
  ├─ Permission check: ~5ms
  ├─ Device state update: ~2ms
  ├─ Action logging: ~10ms
  └─ Total operation time: ~20ms per device

Room Booking Operation:
  ├─ Availability check: ~15ms
  ├─ Booking creation: ~5ms
  ├─ Conflict detection: ~10ms
  └─ Total operation time: ~30ms per booking

Report Generation:
  ├─ Data collection: ~50ms
  ├─ File I/O: ~25ms
  ├─ Total operation time: ~100ms per report
```

---

This demonstration shows:
1. **Role-Based Access Control**: Different menus and permissions per role
2. **Exception Handling**: Try-catch blocks for UnauthorizedAccessException and RoomNotAvailableException
3. **File I/O**: Real activity logging and report generation
4. **Inheritance & Polymorphism**: Different device types and user roles
5. **Overloading**: Multiple method signatures being used
6. **Varargs**: Variable number of arguments in methods
7. **Wrapper Classes**: Double and Integer usage
8. **Nested Classes**: Room.Booking nested class functionality
9. **Interfaces**: Controllable and Loggable implementations
10. **Encapsulation**: Private/protected fields with public getters/setters

