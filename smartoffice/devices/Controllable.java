package smartoffice.devices;

// Requirement #5: Interface - Controllable interface for device operations
/**
 * Interface defining controllable operations for smart devices.
 * Implements contract for devices that can be controlled.
 */
public interface Controllable {
    
    /**
     * Controls the device with given parameters.
     * @param command The control command (ON, OFF, ADJUST, etc.)
     * @param value Optional control value
     */
    void controlDevice(String command, String value);
    
    /**
     * Retrieves the current status of the device.
     * @return Current status string
     */
    String getStatus();
}
