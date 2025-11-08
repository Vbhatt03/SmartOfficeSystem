package smartoffice;

import smartoffice.devices.*;
import smartoffice.facilities.AttendanceSystem;
import smartoffice.facilities.Room;
import smartoffice.users.*;
import smartoffice.utils.FileLogger;
import smartoffice.exceptions.*;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.io.IOException;
import java.util.*;

// Requirement #2: Package - All in smartoffice package
/**
 * Smart Office Management System - Main CLI Driver
 * 
 * This class handles all user interactions via command-line interface.
 * Requirement #11: I/O Operations - Scanner for user input
 */
public class SmartOfficeCLI {
    
    private Scanner scanner;
    private Map<String, User> users;
    private Map<String, SmartDevice> devices;
    private Map<String, Room> rooms;
    private AttendanceSystem attendanceSystem;
    private User currentUser;
    
    public SmartOfficeCLI() {
        this.scanner = new Scanner(System.in);
        this.users = new HashMap<>();
        this.devices = new HashMap<>();
        this.rooms = new HashMap<>();
        this.attendanceSystem = new AttendanceSystem();
        this.currentUser = null;
        
        // Initialize system
        initializeSystem();
    }
    
    /**
     * Initialize sample users, devices, and rooms.
     */
    private void initializeSystem() {
        FileLogger.clearLog();
        
        // Create sample users
        Admin admin = new Admin("ADM001", "admin", "admin123", "AdminZone");
        Manager manager = new Manager("MGR001", "manager", "manager123", "Floor1", "Engineering");
        Employee emp1 = new Employee("EMP001", "john", "emp123", "Floor1", "Engineering");
        Employee emp2 = new Employee("EMP002", "jane", "emp123", "Floor2", "Sales");
        
        users.put(admin.getUserId(), admin);
        users.put(manager.getUserId(), manager);
        users.put(emp1.getUserId(), emp1);
        users.put(emp2.getUserId(), emp2);
        
        // Create sample devices
        SmartLight light1 = new SmartLight("DEV001", "Conference Room Light");
        SmartAC ac1 = new SmartAC("DEV002", "Conference Room AC");
        SmartProjector proj1 = new SmartProjector("DEV003", "Conference Room Projector");
        SmartBlind blind1 = new SmartBlind("DEV004", "Conference Room Blind");
        
        SmartLight light2 = new SmartLight("DEV005", "Office Light");
        SmartAC ac2 = new SmartAC("DEV006", "Office AC");
        SmartBlind blind2 = new SmartBlind("DEV007", "Office Blind");
        
        devices.put(light1.getDeviceId(), light1);
        devices.put(ac1.getDeviceId(), ac1);
        devices.put(proj1.getDeviceId(), proj1);
        devices.put(blind1.getDeviceId(), blind1);
        devices.put(light2.getDeviceId(), light2);
        devices.put(ac2.getDeviceId(), ac2);
        devices.put(blind2.getDeviceId(), blind2);
        
        // Create sample rooms
        Room confRoom = new Room("ROOM001", "Conference Room A", "ConferenceRoom", 10);
        confRoom.addDevice(light1);
        confRoom.addDevice(ac1);
        confRoom.addDevice(proj1);
        confRoom.addDevice(blind1);
        
        Room meetRoom = new Room("ROOM002", "Meeting Room B", "MeetingRoom", 6);
        meetRoom.addDevice(light2);
        meetRoom.addDevice(ac2);
        meetRoom.addDevice(blind2);
        
        rooms.put(confRoom.getRoomId(), confRoom);
        rooms.put(meetRoom.getRoomId(), meetRoom);
        
        FileLogger.log("System initialized with 3 users, 7 devices, 2 rooms");
    }
    
    /**
     * Main application loop.
     */
    public void start() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   SMART OFFICE MANAGEMENT SYSTEM v1.0      ║");
        System.out.println("║   (OOP Project - Java Implementation)       ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        boolean running = true;
        while (running) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
        
        scanner.close();
        System.out.println("\n[System] Goodbye! Logging off...");
        FileLogger.log("User " + (currentUser != null ? currentUser.getUsername() : "Unknown") + " logged out");
    }
    
    /**
     * Display login menu.
     */
    private void showLoginMenu() {
        System.out.println("\n┌────────────────── LOGIN MENU ──────────────┐");
        System.out.println("│ 1. Login                                   │");
        System.out.println("│ 2. Exit                                    │");
        System.out.println("└────────────────────────────────────────────┘");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                handleLogin();
                break;
            case "2":
                System.exit(0);
                break;
            default:
                System.out.println("[ERROR] Invalid option!");
        }
    }
    
    /**
     * Handle user login.
     * Requirement #8: Exception Handling - Authentication
     */
    private void handleLogin() {
        System.out.print("\nEnter User ID: ");
        String userId = scanner.nextLine().trim();
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        
        User user = users.get(userId);
        
        try {
            if (user == null) {
                throw new UnauthorizedAccessException("User ID not found: " + userId);
            }
            
            if (!user.authenticate(password)) {
                throw new UnauthorizedAccessException("Incorrect password for user: " + userId);
            }
            
            currentUser = user;
            System.out.println("\n✓ Login successful! Welcome, " + user.getUsername() + " (" + user.getRole() + ")");
            FileLogger.log("User " + user.getUsername() + " logged in successfully");
            
        } catch (UnauthorizedAccessException e) {
            System.out.println("\n✗ Login failed: " + e.getMessage());
            FileLogger.log("Failed login attempt for user: " + userId);
        }
    }
    
    /**
     * Display main menu based on user role.
     */
    private void showMainMenu() {
        System.out.println("\n┌────────────── MAIN MENU [" + currentUser.getRole() + "] ──────────┐");
        System.out.println("│ 1. Device Control                          │");
        System.out.println("│ 2. View Room Status                        │");
        System.out.println("│ 3. Book Meeting Room                       │");
        System.out.println("│ 4. Check-in/out (Attendance)               │");
        System.out.println("│ 5. View Energy Report                      │");
        if (currentUser instanceof Admin || currentUser instanceof Manager) {
            System.out.println("│ 6. Generate Reports                        │");
        }
        System.out.println("│ 7. View Device Status                      │");
        System.out.println("│ 8. Logout                                  │");
        System.out.println("└────────────────────────────────────────────┘");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                handleDeviceControl();
                break;
            case "2":
                handleViewRooms();
                break;
            case "3":
                handleBookRoom();
                break;
            case "4":
                handleAttendance();
                break;
            case "5":
                handleEnergyReport();
                break;
            case "6":
                if (currentUser instanceof Admin || currentUser instanceof Manager) {
                    handleGenerateReports();
                } else {
                    System.out.println("[ERROR] Insufficient permissions!");
                }
                break;
            case "7":
                handleViewDeviceStatus();
                break;
            case "8":
                currentUser = null;
                System.out.println("\n✓ Logged out successfully");
                break;
            default:
                System.out.println("[ERROR] Invalid option!");
        }
    }
    
    /**
     * Handle device control operations.
     * Requirement #8: Exception Handling - Device control
     */
    private void handleDeviceControl() {
        System.out.println("\n┌────────── DEVICE CONTROL ──────────┐");
        System.out.println("│ Available Devices:                 │");
        int idx = 1;
        List<SmartDevice> deviceList = new ArrayList<>(devices.values());
        for (SmartDevice dev : deviceList) {
            System.out.printf("│ %d. %s (%s)        │\n", idx++, dev.getName(), dev.getDeviceId());
        }
        System.out.println("└────────────────────────────────────┘");
        
        System.out.print("Select device (number): ");
        try {
            int devIdx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (devIdx < 0 || devIdx >= deviceList.size()) {
                throw new DeviceControlException("Invalid device selection");
            }
            
            SmartDevice device = deviceList.get(devIdx);
            
            if (!currentUser.canControlDevice(device.getClass().getSimpleName())) {
                throw new UnauthorizedAccessException(
                    "You don't have permission to control " + device.getName());
            }
            
            System.out.println("\n[" + device.getName() + "] Commands: ON, OFF, " +
                             (device instanceof SmartLight ? "BRIGHTNESS 0-100" :
                              device instanceof SmartAC ? "TEMPERATURE 16-30" :
                              device instanceof SmartProjector ? "LAMP true/false, INPUT HDMI/WiFi" :
                              device instanceof SmartBlind ? "POSITION 0-100, OPEN, CLOSE" : ""));
            
            System.out.print("Enter command: ");
            String command = scanner.nextLine().trim().toUpperCase();
            
            if (command.startsWith("BRIGHTNESS") || command.startsWith("TEMPERATURE") ||
                command.startsWith("POSITION") || command.startsWith("INPUT") ||
                command.startsWith("LAMP")) {
                
                String[] parts = command.split(" ", 2);
                device.controlDevice(parts[0], parts.length > 1 ? parts[1] : "");
            } else if (command.equals("ON")) {
                device.turnOn("Manual control via CLI");
            } else if (command.equals("OFF")) {
                device.turnOff("Manual control via CLI");
            } else {
                System.out.println("[ERROR] Unknown command!");
                return;
            }
            
            System.out.println("\n✓ " + device.getName() + " updated");
            System.out.println("   " + device.getStatus());
            FileLogger.log("User " + currentUser.getUsername() + " controlled device: " + device.getDeviceId());
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid input: " + e.getMessage());
        } catch (DeviceControlException | UnauthorizedAccessException e) {
            System.out.println("[ERROR] " + e.getMessage());
            FileLogger.log("Device control error: " + e.getMessage());
        }
    }
    
    /**
     * View room status and occupancy.
     */
    private void handleViewRooms() {
        System.out.println("\n┌─────── ROOM STATUS ──────┐");
        for (Room room : rooms.values()) {
            System.out.println(room);
            if (!room.getBookings().isEmpty()) {
                System.out.println("  Bookings:");
                for (Room.Booking booking : room.getBookings()) {
                    System.out.println("    - " + booking.toString());
                }
            }
        }
        System.out.println("└───────────────────────────┘");
    }
    
    /**
     * Handle room booking.
     * Requirement #8: Exception Handling - Room availability
     */
    private void handleBookRoom() {
        if (!(currentUser instanceof Employee)) {
            if (!(currentUser instanceof Manager)) {
                System.out.println("[ERROR] Only employees and managers can book rooms!");
                return;
            }
        }
        
        System.out.println("\n┌────────── BOOK ROOM ──────────┐");
        List<String> roomList = new ArrayList<>(rooms.keySet());
        int idx = 1;
        for (String roomId : roomList) {
            Room room = rooms.get(roomId);
            System.out.printf("│ %d. %s (Occupied: %s)   │\n", idx++, room.getRoomName(),
                            room.isOccupied() ? "Yes" : "No");
        }
        System.out.println("└───────────────────────────────┘");
        
        System.out.print("Select room (number): ");
        try {
            int roomIdx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (roomIdx < 0 || roomIdx >= roomList.size()) {
                throw new RoomNotAvailableException();
            }
            
            Room room = rooms.get(roomList.get(roomIdx));
            LocalDateTime start = LocalDateTime.now().plusHours(1);
            LocalDateTime end = start.plusHours(1);
            
            Room.Booking booking = room.bookRoom(currentUser, start, end);
            System.out.println("\n✓ Room booked successfully!");
            System.out.println("   " + booking.toString());
            FileLogger.log("Room booked by " + currentUser.getUsername() + ": " + room.getRoomId());
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid input!");
        } catch (RoomNotAvailableException e) {
            System.out.println("[ERROR] " + e.getMessage());
            FileLogger.log("Room booking failed: " + e.getMessage());
        }
    }
    
    /**
     * Handle employee check-in/out.
     */
    private void handleAttendance() {
        if (!(currentUser instanceof Employee)) {
            System.out.println("[ERROR] Only employees can use attendance system!");
            return;
        }
        
        Employee emp = (Employee) currentUser;
        
        System.out.println("\n┌────── ATTENDANCE ──────┐");
        System.out.println("│ 1. Check-in (RFID)     │");
        System.out.println("│ 2. Check-in (Facial)   │");
        System.out.println("│ 3. Check-out (RFID)    │");
        System.out.println("│ 4. Check-out (Facial)  │");
        System.out.println("└────────────────────────┘");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                attendanceSystem.checkInRFID(emp);
                System.out.println("✓ Checked in via RFID");
                FileLogger.log("Employee " + emp.getUsername() + " checked in via RFID");
                break;
            case "2":
                attendanceSystem.checkInFacial(emp);
                System.out.println("✓ Checked in via Facial Recognition");
                FileLogger.log("Employee " + emp.getUsername() + " checked in via Facial");
                break;
            case "3":
                attendanceSystem.checkOutRFID(emp);
                System.out.println("✓ Checked out via RFID");
                FileLogger.log("Employee " + emp.getUsername() + " checked out via RFID");
                break;
            case "4":
                attendanceSystem.checkOutFacial(emp);
                System.out.println("✓ Checked out via Facial Recognition");
                FileLogger.log("Employee " + emp.getUsername() + " checked out via Facial");
                break;
            default:
                System.out.println("[ERROR] Invalid option!");
        }
    }
    
    /**
     * Display energy report.
     * Requirement #9: Overloaded Methods - Multiple report formats
     */
    private void handleEnergyReport() {
        System.out.println("\n┌────────── ENERGY REPORT ──────────┐");
        System.out.println("│ Device Energy Usage:               │");
        double totalEnergy = 0.0;
        for (SmartDevice device : devices.values()) {
            double energy = device.getEnergyUsage("1hr");
            totalEnergy += energy;
            System.out.printf("│ %s: %.2f W             │\n",
                            String.format("%-25s", device.getName()), energy);
        }
        System.out.printf("│ TOTAL: %.2f W              │\n", totalEnergy);
        System.out.println("└────────────────────────────────────┘");
    }
    
    /**
     * Handle report generation.
     * Requirement #11: I/O Operations - File handling
     */
    private void handleGenerateReports() {
        if (!currentUser.canGenerateReports()) {
            System.out.println("[ERROR] You don't have permission to generate reports!");
            return;
        }
        
        System.out.println("\n┌───────── GENERATE REPORTS ─────────┐");
        System.out.println("│ 1. Daily Attendance Report          │");
        System.out.println("│ 2. Weekly Attendance Report         │");
        System.out.println("│ 3. Monthly Attendance Report        │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Choose report type: ");
        
        try {
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    attendanceSystem.generateDailyReport(LocalDate.now());
                    System.out.println("✓ Daily report generated: attendance_report_" +
                                     LocalDate.now() + ".txt");
                    FileLogger.log("Daily report generated by " + currentUser.getUsername());
                    break;
                case "2":
                    attendanceSystem.generateWeeklyReport(LocalDate.now(),
                        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday");
                    System.out.println("✓ Weekly report generated: attendance_weekly_" +
                                     LocalDate.now() + ".txt");
                    FileLogger.log("Weekly report generated by " + currentUser.getUsername());
                    break;
                case "3":
                    attendanceSystem.generateMonthlyReport(2025, 11);
                    System.out.println("✓ Monthly report generated: attendance_monthly_2025_11.txt");
                    FileLogger.log("Monthly report generated by " + currentUser.getUsername());
                    break;
                default:
                    System.out.println("[ERROR] Invalid option!");
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Failed to generate report: " + e.getMessage());
        }
    }
    
    /**
     * View device status and details.
     */
    private void handleViewDeviceStatus() {
        System.out.println("\n┌────────── DEVICE STATUS ──────────┐");
        for (SmartDevice device : devices.values()) {
            System.out.println(device.getStatus());
        }
        System.out.println("└────────────────────────────────────┘");
    }
    
    /**
     * Main entry point.
     */
    public static void main(String[] args) {
        // Requirement #1: OOP Project in Java using all required concepts
        SmartOfficeCLI system = new SmartOfficeCLI();
        system.start();
    }
}
