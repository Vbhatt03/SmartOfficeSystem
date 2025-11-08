package smartoffice.users;

// Requirement #7: Inheritance - Admin user with full control
/**
 * Administrator user with full system access.
 */
public class Admin extends User {
    
    // Requirement #10: Overloaded Constructors
    public Admin() {
        super();
        this.role = "ADMIN";
    }
    
    public Admin(String userId, String username, String password) {
        super(userId, username, password, "AdminZone");
        this.role = "ADMIN";
    }
    
    public Admin(String userId, String username, String password, String zone) {
        super(userId, username, password, zone);
        this.role = "ADMIN";
    }
    
    @Override
    public boolean canControlDevice(String deviceType) {
        // Admins can control all devices
        return true;
    }
    
    @Override
    public boolean canBookRoom(String roomType) {
        // Admins can book any room
        return true;
    }
    
    @Override
    public boolean canGenerateReports() {
        // Admins can generate all reports
        return true;
    }
    
    /**
     * Admin can override room bookings.
     */
    public void overrideRoomBooking(String roomId) {
        logAction("OVERRIDE_BOOKING for room: " + roomId);
    }
    
    /**
     * Admin can reset system settings.
     */
    public void resetSystemSettings() {
        logAction("SYSTEM_RESET initiated");
    }
}
