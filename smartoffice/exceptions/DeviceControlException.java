package smartoffice.exceptions;

// Requirement #8: Exception Handling - Custom exception for device control errors
/**
 * Custom exception thrown when device control operations fail.
 */
public class DeviceControlException extends Exception {
    
    public DeviceControlException(String message) {
        super(message);
    }
    
    public DeviceControlException(String message, Throwable cause) {
        super(message, cause);
    }
}
