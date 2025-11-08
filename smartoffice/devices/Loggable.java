package smartoffice.devices;

// Requirement #5: Interface - Loggable interface for multiple inheritance
/**
 * Interface for logging actions across the system.
 * Supports multiple inheritance with Controllable.
 */
public interface Loggable {
    
    /**
     * Logs an action performed on the device/entity.
     * @param action The action performed
     * @param details Details about the action
     */
    void logAction(String action, String details);
    
    /**
     * Retrieves the action log.
     * @return String representation of the log
     */
    String getActionLog();
}
