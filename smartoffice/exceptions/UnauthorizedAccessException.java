package smartoffice.exceptions;

// Requirement #8: Exception Handling - Custom exception for unauthorized access
/**
 * Custom exception thrown when a user attempts unauthorized access to resources.
 */
public class UnauthorizedAccessException extends Exception {
    
    // Requirement #10: Overloaded Constructors - Multiple constructors
    public UnauthorizedAccessException() {
        super("Access denied: Unauthorized user action.");
    }
    
    public UnauthorizedAccessException(String message) {
        super(message);
    }
    
    public UnauthorizedAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
