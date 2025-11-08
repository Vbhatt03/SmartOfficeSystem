package smartoffice.exceptions;

// Requirement #8: Exception Handling - Custom exception for room unavailability
/**
 * Custom exception thrown when a room is not available for booking.
 */
public class RoomNotAvailableException extends Exception {
    
    // Requirement #10: Overloaded Constructors
    public RoomNotAvailableException() {
        super("Room is not available for the requested time slot.");
    }
    
    public RoomNotAvailableException(String roomName, String timeSlot) {
        super(String.format("Room '%s' is not available at %s", roomName, timeSlot));
    }
    
    public RoomNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
