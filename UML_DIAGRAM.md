# UML Diagram - Smart Office Management System

## Class Diagram (PlantUML Format)

```plantuml
@startuml SmartOfficeManagementSystem

!theme plain
skinparam backgroundColor #FFFFFF
skinparam classBackgroundColor #E1F5FE
skinparam classBorderColor #01579B
skinparam arrowColor #01579B

' ==================== INTERFACES ====================

interface Controllable {
    + controlDevice(command: String, value: String): void
    + getStatus(): String
}

interface Loggable {
    + logAction(action: String, details: String): void
    + getActionLog(): String
}

' ==================== EXCEPTIONS ====================

class UnauthorizedAccessException << Exception >> {
    + UnauthorizedAccessException()
    + UnauthorizedAccessException(message: String)
    + UnauthorizedAccessException(message: String, cause: Throwable)
}

class RoomNotAvailableException << Exception >> {
    + RoomNotAvailableException()
    + RoomNotAvailableException(roomName: String, timeSlot: String)
    + RoomNotAvailableException(message: String, cause: Throwable)
}

class DeviceControlException << Exception >> {
    + DeviceControlException(message: String)
    + DeviceControlException(message: String, cause: Throwable)
}

' ==================== SMART DEVICES ====================

abstract class SmartDevice << Abstract >> {
    # deviceId: String
    # name: String
    # status: boolean
    # powerUsage: double
    # actionLog: List<String>
    ---
    + SmartDevice()
    + SmartDevice(deviceId: String, name: String)
    + SmartDevice(deviceId: String, name: String, powerUsage: double)
    + turnOn(): void
    + turnOn(reason: String): void
    + turnOff(): void
    + turnOff(reason: String): void
    + {abstract} getEnergyUsage(periods: String...): double
    + calculateAveragePower(wattages: int...): double
    # {abstract} controlDevice(command: String, value: String): void
    + {abstract} getStatus(): String
    + getDeviceId(): String
    + getName(): String
    + isOn(): boolean
    + getPowerUsage(): double
}

class SmartLight {
    - brightness: int
    ---
    + SmartLight()
    + SmartLight(deviceId: String, name: String)
    + SmartLight(deviceId: String, name: String, brightness: int)
    - calculatePowerForBrightness(brightness: int): double
    + controlDevice(command: String, value: String): void
    + getEnergyUsage(periods: String...): double
    + getStatus(): String
    + getBrightness(): int
}

class SmartAC {
    - temperature: int
    - {static} MIN_TEMP: int = 16
    - {static} MAX_TEMP: int = 30
    ---
    + SmartAC()
    + SmartAC(deviceId: String, name: String)
    + SmartAC(deviceId: String, name: String, temperature: int)
    - calculatePowerForTemperature(temp: int): double
    + controlDevice(command: String, value: String): void
    + getEnergyUsage(periods: String...): double
    + getStatus(): String
    + getTemperature(): int
}

class SmartProjector {
    - inputSource: String
    - lampActive: boolean
    ---
    + SmartProjector()
    + SmartProjector(deviceId: String, name: String)
    + SmartProjector(deviceId: String, name: String, inputSource: String)
    + controlDevice(command: String, value: String): void
    + getEnergyUsage(periods: String...): double
    + getStatus(): String
    + getInputSource(): String
    + isLampActive(): boolean
}

class SmartBlind {
    - position: int
    ---
    + SmartBlind()
    + SmartBlind(deviceId: String, name: String)
    + SmartBlind(deviceId: String, name: String, initialPosition: int)
    + controlDevice(command: String, value: String): void
    + getEnergyUsage(periods: String...): double
    + getStatus(): String
    + getPosition(): int
}

SmartDevice --|> Controllable
SmartDevice --|> Loggable
SmartLight --|> SmartDevice
SmartAC --|> SmartDevice
SmartProjector --|> SmartDevice
SmartBlind --|> SmartDevice

' ==================== USERS ====================

abstract class User << Abstract >> {
    # userId: String
    # username: String
    # passwordHash: String
    # role: String
    # zone: String
    # loginTime: LocalDateTime
    # actionHistory: List<String>
    ---
    + User()
    + User(userId: String, username: String, password: String, zone: String)
    + {abstract} canControlDevice(deviceType: String): boolean
    + {abstract} canBookRoom(roomType: String): boolean
    + {abstract} canGenerateReports(): boolean
    + logAction(action: String): void
    + getActionHistory(): List<String>
    + authenticate(password: String): boolean
    + canAccess(): boolean
    + canAccess(resourceId: String): boolean
    + canAccess(resourceId: String, requiredRole: String): boolean
    + getUserId(): String
    + getUsername(): String
    + getRole(): String
    + getZone(): String
}

class Admin {
    + Admin()
    + Admin(userId: String, username: String, password: String)
    + Admin(userId: String, username: String, password: String, zone: String)
    + canControlDevice(deviceType: String): boolean
    + canBookRoom(roomType: String): boolean
    + canGenerateReports(): boolean
    + overrideRoomBooking(roomId: String): void
    + resetSystemSettings(): void
}

class Manager {
    - teamName: String
    ---
    + Manager()
    + Manager(userId: String, username: String, password: String, zone: String)
    + Manager(userId: String, username: String, password: String, zone: String, teamName: String)
    + canControlDevice(deviceType: String): boolean
    + canBookRoom(roomType: String): boolean
    + canGenerateReports(): boolean
    + assignDeviceToTeam(deviceId: String): void
    + generateTeamReport(): void
    + getTeamName(): String
}

class Employee {
    - department: String
    - employeeId: String
    ---
    + Employee()
    + Employee(userId: String, username: String, password: String, zone: String)
    + Employee(userId: String, username: String, password: String, zone: String, department: String)
    + canControlDevice(deviceType: String): boolean
    + canBookRoom(roomType: String): boolean
    + canGenerateReports(): boolean
    + bookMeetingRoom(roomId: String, timeSlot: String): void
    + checkIn(): void
    + checkOut(): void
    + getDepartment(): String
    + getEmployeeId(): String
}

Admin --|> User
Manager --|> User
Employee --|> User

' ==================== FACILITIES ====================

class Room {
    - roomId: String
    - roomName: String
    - roomType: String
    - capacity: int
    - occupied: boolean
    - devices: List<SmartDevice>
    - bookings: List<Booking>
    ---
    + Room()
    + Room(roomId: String, roomName: String, roomType: String, capacity: int)
    + bookRoom(user: User, startTime: LocalDateTime, endTime: LocalDateTime): Booking
    + isAvailable(startTime: LocalDateTime, endTime: LocalDateTime): boolean
    + isAvailable(): boolean
    + cancelBooking(bookingId: String): void
    + addDevice(device: SmartDevice): void
    + removeDevice(deviceId: String): void
    + getTotalEnergyUsage(periods: String...): double
    + getRoomId(): String
    + getRoomName(): String
    + getRoomType(): String
    + getCapacity(): int
    + isOccupied(): boolean
    + getDevices(): List<SmartDevice>
    + getBookings(): List<Booking>
}

class Room.Booking << Nested >> {
    - bookingId: String
    - bookedBy: User
    - startTime: LocalDateTime
    - endTime: LocalDateTime
    - status: String
    ---
    + Booking(bookedBy: User, startTime: LocalDateTime, endTime: LocalDateTime)
    + isOverlapping(start: LocalDateTime, end: LocalDateTime): boolean
    + cancel(): void
    + complete(): void
    + getBookingId(): String
    + getBookedBy(): User
    + getStartTime(): LocalDateTime
    + getEndTime(): LocalDateTime
    + getStatus(): String
    + getRoom(): Room
}

Room *-- Room.Booking : contains 1..* >
Room o-- SmartDevice : manages 0..* >

class AttendanceSystem {
    - employeeRecords: Map<String, List<AttendanceRecord>>
    - formatter: DateTimeFormatter
    ---
    + AttendanceSystem()
    + checkInRFID(employee: Employee): void
    + checkInFacial(employee: Employee): void
    + checkOutRFID(employee: Employee): void
    + checkOutFacial(employee: Employee): void
    - checkIn(employee: Employee, method: String): void
    - checkOut(employee: Employee, method: String): void
    + generateDailyReport(date: LocalDate): void
    + generateWeeklyReport(startDate: LocalDate, days: String...): void
    + generateMonthlyReport(year: int, month: int): void
    + getEmployeeAttendance(employeeId: String): List<AttendanceRecord>
}

class AttendanceSystem.AttendanceRecord << Inner >> {
    - employeeId: String
    - employeeName: String
    - timestamp: LocalDateTime
    - isCheckIn: boolean
    - method: String
    ---
    + AttendanceRecord(employee: Employee, method: String, isCheckIn: boolean)
    + getTimestamp(): LocalDateTime
    + isCheckIn(): boolean
}

AttendanceSystem *-- AttendanceSystem.AttendanceRecord

' ==================== UTILITIES ====================

class EncryptionUtil {
    + {static} encrypt(plainText: String): String
    + {static} decrypt(encryptedText: String): String
    + {static} hashPassword(password: String): String
}

class FileLogger {
    - {static} LOG_FILE: String = "activity_log.txt"
    - {static} FORMATTER: DateTimeFormatter
    ---
    + {static} log(logMessage: String): void
    + {static} logMultiple(entries: String...): void
    + {static} clearLog(): void
}

class EnergyCalculator {
    + {static} calculateEnergyCost(powerWatts: double, hours: double, costPerKWh: double): Double
    + {static} calculateEnergyKWh(powerWatts: double, hours: double): Double
    + {static} calculateAveragePower(measurements: int...): Integer
}

' ==================== MAIN DRIVER ====================

class SmartOfficeCLI {
    - scanner: Scanner
    - users: Map<String, User>
    - devices: Map<String, SmartDevice>
    - rooms: Map<String, Room>
    - attendanceSystem: AttendanceSystem
    - currentUser: User
    ---
    + SmartOfficeCLI()
    - initializeSystem(): void
    + start(): void
    - showLoginMenu(): void
    - handleLogin(): void
    - showMainMenu(): void
    - handleDeviceControl(): void
    - handleViewRooms(): void
    - handleBookRoom(): void
    - handleAttendance(): void
    - handleEnergyReport(): void
    - handleGenerateReports(): void
    - handleViewDeviceStatus(): void
    + {static} main(args: String[]): void
}

SmartOfficeCLI --> User : uses
SmartOfficeCLI --> SmartDevice : manages
SmartOfficeCLI --> Room : manages
SmartOfficeCLI --> AttendanceSystem : uses
SmartOfficeCLI --> FileLogger : uses
SmartOfficeCLI --> EncryptionUtil : uses

' ==================== RELATIONSHIPS ====================

User --> SmartDevice : controls
User --> Room : books
Employee --> AttendanceSystem : uses

@enduml
```

---

## Package Dependency Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                   smartoffice                               │
│                                                              │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  SmartOfficeCLI (main entry point)                  │   │
│  │  - Orchestrates all system operations                │   │
│  │  - Handles CLI user input                            │   │
│  └──────────────────────────────────────────────────────┘   │
│         ↓              ↓              ↓              ↓       │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐    │
│  │ devices  │  │  users   │  │ facilities│  │  utils   │    │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘    │
│         │              │              │              │       │
│    • Smart           • User         • Room           │       │
│      Device         • Admin        • Attendance      │       │
│    • SmartLight     • Manager        System      • Encryption│
│    • SmartAC        • Employee                   • FileLogger│
│    • SmartProjector                           • EnergyCalc   │
│    • SmartBlind                                 │            │
│    • Controllable                               │            │
│    • Loggable                              ┌────────┐        │
│                                           │ exceptions         │
│                                           │ • Custom           │
│                                           │   Exceptions       │
│                                           └────────┘          │
└─────────────────────────────────────────────────────────────┘
```

---

## Sequence Diagram - Device Control Workflow

```
User          SmartOfficeCLI    SmartDevice    FileLogger
 │                  │                │            │
 │─Select Device─→  │                │            │
 │                  │─Check Permission│            │
 │                  │  (User Role)    │            │
 │                  │←─Permission OK  │            │
 │                  │                 │            │
 │─Enter Command──→ │                 │            │
 │                  │─Execute Control │            │
 │                  │    Command      │            │
 │                  │                 │            │
 │                  │    ┌────────────┘            │
 │                  │    │ Update Device State     │
 │                  │←───┘                        │
 │                  │─Log Action─────────────────→│
 │                  │                 │            │
 │                  │                 │  ┌────────┘
 │                  │                 │  │ Write to
 │                  │                 │  │ activity_log.txt
 │                  │                 │←─┘
 │                  │
 │←─Display Status──│
 │                  │
```

---

## Sequence Diagram - Room Booking Workflow

```
Employee      SmartOfficeCLI    Room        Booking    FileLogger
 │                 │             │           │          │
 │─Request Booking│             │           │          │
 │                 │             │           │          │
 │                 │─Select Room │           │          │
 │                 │             │           │          │
 │─Enter Time Slot│             │           │          │
 │                 │             │           │          │
 │                 │─Book Room───│           │          │
 │                 │             │           │          │
 │                 │  ┌──────────┘           │          │
 │                 │  │ Check Availability   │          │
 │                 │  │ Verify Conflicts     │          │
 │                 │←──┐                     │          │
 │                 │   │ If Available:       │          │
 │                 │───Create Booking───────→│          │
 │                 │             │           │          │
 │                 │             │←─Booking Object      │
 │                 │             │           │          │
 │                 │─Log Action─────────────────────────→│
 │                 │             │           │          │
 │                 │             │           │  ┌───────┘
 │                 │             │           │  │ Record
 │                 │             │           │←─┘ to Log
 │                 │             │           │          │
 │←─Confirmation───│             │           │          │
 │                 │             │           │          │
```

---

## State Diagram - SmartDevice States

```
                    ┌─────────────┐
                    │   Created   │
                    └──────┬──────┘
                           │
                    ┌──────▼──────┐
                    │     OFF     │
                    │  (Idle)     │
                    └──────┬──────┘
                           │ turnOn()
                    ┌──────▼──────┐
                    │      ON     │ ◄──────┐
                    │  (Active)   │        │
                    └──────┬──────┘        │
                           │ turnOff()    │
                           │              │
                      (Update status)  controlDevice()
                           │              │
                    ┌──────▼──────┐        │
                    │   Logging   │───────┘
                    │  (ActionLog)│
                    └─────────────┘
```

---

## Data Flow Diagram - System Operations

```
                        ┌─────────────────┐
                        │  User Input     │
                        │   (Scanner)     │
                        └────────┬────────┘
                                 │
                    ┌────────────▼────────────┐
                    │  SmartOfficeCLI Menu    │
                    └────────┬───────┬────────┘
                             │       │
                    ┌────────▼────┐ │
                    │   Device    │ │
                    │  Control    │ │
                    └────┬───┬────┘ │
                         │   │      │
                    ┌────▼┐ ┌▼────┐ │
                    │Device│ │User │ │
                    │Status│ │Auth │ │
                    └────┬─┘ └─┬──┘ │
                         │    │    │
              ┌──────────▼┬───▼──┬──▼────────────┐
              │           │      │               │
         ┌────▼────┐ ┌────▼──┐ ┌▼────────┐ ┌────▼─────┐
         │FileLogger │ Encrypt │ Room    │ │Attendance │
         │          │Util     │ Booking │ │ System    │
         └────┬────┘ └────┬──┘ └─┬──────┘ └────┬─────┘
              │           │      │             │
              └───────────┬──────┬─────────────┘
                          │      │
                    ┌─────▼──────▼────┐
                    │   Output Files  │
                    │                 │
                    │ • activity_log  │
                    │   .txt          │
                    │                 │
                    │ • attendance_   │
                    │   report_*.txt  │
                    └─────────────────┘
```

---

## Inheritance Hierarchy - Visual

```
                    ┌─────────────────┐
                    │   Exception     │
                    │   (Java.lang)   │
                    └────────┬────────┘
                             │
            ┌────────────────┼────────────────┐
            │                │                │
      ┌─────▼──────┐  ┌──────▼──────┐  ┌─────▼──────────────┐
      │ Unauthorized│  │RoomNotAvailable│ DeviceControl   │
      │AccessExcept.│  │Exception       │ Exception       │
      └──────────────┘  └──────────────┘  └─────────────────┘

                    ┌─────────────────┐
                    │  SmartDevice    │◄──┐ implements Controllable
                    │   <<Abstract>>  │◄──┐ implements Loggable
                    └────────┬────────┘
                             │
          ┌──────────────────┼──────────────────┐
          │                  │                  │
    ┌─────▼────┐      ┌──────▼──────┐   ┌──────▼──────┐
    │SmartLight │      │  SmartAC    │   │SmartProjector
    └──────────┘      └─────────────┘   └──────────────┘
                                                │
                                          ┌─────▼──────┐
                                          │ SmartBlind │
                                          └────────────┘

                      ┌─────────────────┐
                      │     User        │
                      │  <<Abstract>>   │
                      └────────┬────────┘
                               │
                  ┌────────────┼────────────┐
                  │            │            │
              ┌───▼──┐    ┌────▼───┐   ┌───▼──────┐
              │ Admin │    │Manager │   │ Employee │
              └───────┘    └────────┘   └──────────┘
```

---

## Interaction Between Key Components

```
                        START
                         │
                         ▼
              ┌──────────────────────┐
              │ SmartOfficeCLI       │
              │ .main()              │
              └──────────┬───────────┘
                         │
          ┌──────────────┼──────────────┐
          │              │              │
          ▼              ▼              ▼
    ┌─────────┐  ┌──────────┐  ┌────────────┐
    │  Users  │  │ Devices  │  │   Rooms    │
    │ (Roles) │  │          │  │            │
    └────┬────┘  └────┬─────┘  └────┬───────┘
         │            │             │
         │            ▼             │
         │  ┌─────────────────┐    │
         │  │ User Input      │    │
         │  │ (Scanner CLI)   │    │
         │  └────────┬────────┘    │
         │           │             │
         ├───────────┼─────────────┤
         │           │             │
         ▼           ▼             ▼
    ┌─────────┐  ┌───────┐  ┌──────────┐
    │Validate │  │Control│  │  Booking │
    │Access   │  │Device │  │Management│
    └────┬────┘  └───┬───┘  └────┬─────┘
         │           │           │
         └───────────┼───────────┘
                     │
                ┌────▼────────┐
                │   Logging   │
                │ & Reports   │
                └─────────────┘
```

This comprehensive UML documentation covers:
- Full class relationships and inheritance
- Interface implementations
- All public methods and properties
- Package dependencies
- Process workflows
- State transitions
- Data flow
- Interaction patterns
