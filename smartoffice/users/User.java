package smartoffice.users;

import smartoffice.utils.EncryptionUtil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Requirement #7: Hierarchical Inheritance - Base User class
/**
 * Base abstract class for all user types in the system.
 */
public abstract class User {
    
    protected String userId;
    protected String username;
    protected String passwordHash; // Encrypted password
    protected String role;
    protected String zone; // Office zone (e.g., Floor1, Floor2)
    protected LocalDateTime loginTime;
    protected List<String> actionHistory;
    
    // Requirement #10: Overloaded Constructors
    public User() {
        this.userId = "USER_" + System.currentTimeMillis();
        this.username = "Unknown";
        this.passwordHash = "";
        this.zone = "General";
        this.actionHistory = new ArrayList<>();
    }
    
    public User(String userId, String username, String password, String zone) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = EncryptionUtil.encrypt(password);
        this.zone = zone;
        this.actionHistory = new ArrayList<>();
    }
    
    /**
     * Abstract method for role-based access control.
     */
    public abstract boolean canControlDevice(String deviceType);
    
    /**
     * Abstract method for resource access.
     */
    public abstract boolean canBookRoom(String roomType);
    
    /**
     * Abstract method for admin operations.
     */
    public abstract boolean canGenerateReports();
    
    /**
     * Log user action.
     */
    public void logAction(String action) {
        String timestamp = LocalDateTime.now().toString();
        actionHistory.add(String.format("[%s] %s: %s", timestamp, username, action));
    }
    
    /**
     * Get user action history.
     */
    public List<String> getActionHistory() {
        return new ArrayList<>(actionHistory);
    }
    
    /**
     * Authenticate user password.
     */
    public boolean authenticate(String password) {
        return EncryptionUtil.encrypt(password).equals(this.passwordHash);
    }
    
    // Requirement #9: Overloaded Methods
    /**
     * Check if user can access resource without parameters.
     */
    public boolean canAccess() {
        return true; // Base access
    }
    
    /**
     * Check if user can access specific resource.
     */
    public boolean canAccess(String resourceId) {
        return true;
    }
    
    /**
     * Check if user can access resource with specific role.
     */
    public boolean canAccess(String resourceId, String requiredRole) {
        return role.equalsIgnoreCase(requiredRole);
    }
    
    // Getters and setters
    public String getUserId() {
        return userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getRole() {
        return role;
    }
    
    public String getZone() {
        return zone;
    }
    
    public void setZone(String zone) {
        this.zone = zone;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Zone: %s", userId, username, role, zone);
    }
}
