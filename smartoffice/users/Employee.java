package smartoffice.users;

// Requirement #7: Inheritance - Employee user with basic rights
/**
 * Employee user with basic control and booking rights.
 */
public class Employee extends User {
    
    private String department;
    private String employeeId;
    
    // Requirement #10: Overloaded Constructors
    public Employee() {
        super();
        this.role = "EMPLOYEE";
        this.department = "General";
        this.employeeId = "";
    }
    
    public Employee(String userId, String username, String password, String zone) {
        super(userId, username, password, zone);
        this.role = "EMPLOYEE";
        this.department = zone;
        this.employeeId = userId;
    }
    
    public Employee(String userId, String username, String password, String zone, String department) {
        super(userId, username, password, zone);
        this.role = "EMPLOYEE";
        this.department = department;
        this.employeeId = userId;
    }
    
    @Override
    public boolean canControlDevice(String deviceType) {
        // Employees can control only shared devices in common areas: lights and projectors
        // No access to ACs or restricted areas
        return deviceType.equalsIgnoreCase("SmartLight") ||
               deviceType.equalsIgnoreCase("SmartProjector");
    }
    
    @Override
    public boolean canBookRoom(String roomType) {
        // Employees can book meeting rooms
        return roomType.equalsIgnoreCase("MeetingRoom");
    }
    
    @Override
    public boolean canGenerateReports() {
        // Employees cannot generate system reports
        return false;
    }
    
    /**
     * Book a meeting room.
     */
    public void bookMeetingRoom(String roomId, String timeSlot) {
        logAction("ROOM_BOOKING for " + roomId + " at " + timeSlot);
    }
    
    /**
     * Check in using RFID/biometric.
     */
    public void checkIn() {
        logAction("CHECK_IN via RFID/Biometric");
    }
    
    /**
     * Check out using RFID/biometric.
     */
    public void checkOut() {
        logAction("CHECK_OUT via RFID/Biometric");
    }
    
    public String getDepartment() {
        return department;
    }
    
    public String getEmployeeId() {
        return employeeId;
    }
}
