package smartoffice.facilities;

import smartoffice.devices.SmartDevice;
import smartoffice.exceptions.RoomNotAvailableException;
import smartoffice.users.User;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Requirement #12: Nested Class - Booking nested class inside Room
/**
 * Room class representing meeting rooms with booking functionality.
 */
public class Room {
    
    private String roomId;
    private String roomName;
    private String roomType; // MeetingRoom, ConferenceRoom, TrainingRoom
    private int capacity;
    private boolean occupied;
    private List<SmartDevice> devices;
    private List<Booking> bookings;
    
    // Requirement #10: Overloaded Constructors
    public Room() {
        this.roomId = "ROOM_" + System.currentTimeMillis();
        this.roomName = "Unknown Room";
        this.roomType = "MeetingRoom";
        this.capacity = 10;
        this.occupied = false;
        this.devices = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    public Room(String roomId, String roomName, String roomType, int capacity) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.roomType = roomType;
        this.capacity = capacity;
        this.occupied = false;
        this.devices = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    /**
     * Book the room for a specific time slot.
     * Requirement #8: Exception Handling
     */
    public Booking bookRoom(User user, LocalDateTime startTime, LocalDateTime endTime)
            throws RoomNotAvailableException {
        
        // Check if room is available
        if (!isAvailable(startTime, endTime)) {
            throw new RoomNotAvailableException(roomName, startTime.toString());
        }
        
        // Create and add booking
        Booking booking = new Booking(user, startTime, endTime);
        bookings.add(booking);
        this.occupied = true;
        return booking;
    }
    
    /**
     * Check if room is available for given time slot.
     * Requirement #9: Overloaded Methods
     */
    public boolean isAvailable(LocalDateTime startTime, LocalDateTime endTime) {
        for (Booking booking : bookings) {
            if (booking.isOverlapping(startTime, endTime)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Check if room is available (simple check).
     */
    public boolean isAvailable() {
        return !occupied;
    }
    
    /**
     * Cancel a booking.
     */
    public void cancelBooking(String bookingId) {
        bookings.removeIf(b -> b.getBookingId().equals(bookingId));
        if (bookings.isEmpty()) {
            this.occupied = false;
        }
    }
    
    /**
     * Add device to room.
     */
    public void addDevice(SmartDevice device) {
        devices.add(device);
    }
    
    /**
     * Remove device from room.
     */
    public void removeDevice(String deviceId) {
        devices.removeIf(d -> d.getDeviceId().equals(deviceId));
    }
    
    /**
     * Get total energy usage of all devices in room.
     * Requirement #14: Varargs - Multiple time periods
     */
    public double getTotalEnergyUsage(String... periods) {
        double total = 0.0;
        for (SmartDevice device : devices) {
            total += device.getEnergyUsage(periods);
        }
        return total;
    }
    
    // Getters and setters
    public String getRoomId() {
        return roomId;
    }
    
    public String getRoomName() {
        return roomName;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public boolean isOccupied() {
        return occupied;
    }
    
    public List<SmartDevice> getDevices() {
        return new ArrayList<>(devices);
    }
    
    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Capacity: %d, Occupied: %s, Devices: %d",
            roomId, roomName, roomType, capacity, occupied, devices.size());
    }
    
    // ============ REQUIREMENT #12: NESTED CLASS ============
    /**
     * Nested non-static class representing a room booking.
     * Demonstrates requirement #12: Nested Class
     */
    public class Booking {
        private String bookingId;
        private User bookedBy;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private String status; // CONFIRMED, CANCELLED, COMPLETED
        
        public Booking(User bookedBy, LocalDateTime startTime, LocalDateTime endTime) {
            this.bookingId = "BK_" + System.currentTimeMillis();
            this.bookedBy = bookedBy;
            this.startTime = startTime;
            this.endTime = endTime;
            this.status = "CONFIRMED";
        }
        
        /**
         * Check if booking overlaps with given time slot.
         */
        public boolean isOverlapping(LocalDateTime start, LocalDateTime end) {
            return !(endTime.isBefore(start) || startTime.isAfter(end));
        }
        
        /**
         * Cancel this booking.
         */
        public void cancel() {
            this.status = "CANCELLED";
            Room.this.cancelBooking(this.bookingId);
        }
        
        /**
         * Complete this booking.
         */
        public void complete() {
            this.status = "COMPLETED";
        }
        
        // Getters
        public String getBookingId() {
            return bookingId;
        }
        
        public User getBookedBy() {
            return bookedBy;
        }
        
        public LocalDateTime getStartTime() {
            return startTime;
        }
        
        public LocalDateTime getEndTime() {
            return endTime;
        }
        
        public String getStatus() {
            return status;
        }
        
        /**
         * Get room reference from nested class.
         */
        public Room getRoom() {
            return Room.this;
        }
        
        @Override
        public String toString() {
            return String.format("[%s] Room '%s' booked by %s from %s to %s (Status: %s)",
                bookingId, Room.this.roomName, bookedBy.getUsername(),
                startTime, endTime, status);
        }
    }
}
