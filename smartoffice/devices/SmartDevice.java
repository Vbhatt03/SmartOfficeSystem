package smartoffice.devices;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Requirement #4: Abstract Class - Base class for all smart devices
/**
 * Abstract base class for all smart devices in the office.
 * Implements both Controllable and Loggable for multiple inheritance.
 */
public abstract class SmartDevice implements Controllable, Loggable {
    
    // Requirement #3: Package - All in smartoffice package
    protected String deviceId;
    protected String name;
    protected boolean status; // true = ON, false = OFF
    protected double powerUsage; // in watts
    protected List<String> actionLog;
    
    // Requirement #10: Overloaded Constructors
    /**
     * Default constructor with minimal parameters.
     */
    protected SmartDevice() {
        this.deviceId = "DEVICE_" + System.currentTimeMillis();
        this.name = "Unknown Device";
        this.status = false;
        this.powerUsage = 0.0;
        this.actionLog = new ArrayList<>();
    }
    
    /**
     * Constructor with device ID and name.
     */
    protected SmartDevice(String deviceId, String name) {
        this.deviceId = deviceId;
        this.name = name;
        this.status = false;
        this.powerUsage = 0.0;
        this.actionLog = new ArrayList<>();
    }
    
    /**
     * Full constructor with all parameters.
     */
    protected SmartDevice(String deviceId, String name, double powerUsage) {
        this.deviceId = deviceId;
        this.name = name;
        this.status = false;
        this.powerUsage = powerUsage;
        this.actionLog = new ArrayList<>();
    }
    
    // Requirement #9: Overloaded Methods - Multiple versions with different signatures
    /**
     * Turn on the device (no parameters).
     */
    public void turnOn() {
        this.status = true;
        logAction("DEVICE_ON", "Device turned on");
    }
    
    /**
     * Turn on device with reason message.
     * @param reason Reason for turning on
     */
    public void turnOn(String reason) {
        this.status = true;
        logAction("DEVICE_ON", "Device turned on. Reason: " + reason);
    }
    
    /**
     * Turn off the device (no parameters).
     */
    public void turnOff() {
        this.status = false;
        logAction("DEVICE_OFF", "Device turned off");
    }
    
    /**
     * Turn off device with reason message.
     * @param reason Reason for turning off
     */
    public void turnOff(String reason) {
        this.status = false;
        logAction("DEVICE_OFF", "Device turned off. Reason: " + reason);
    }
    
    // Requirement #14: Varargs - Abstract method for multiple energy levels
    /**
     * Abstract method to get energy usage across multiple time periods.
     * Requirement #14: Varargs overloading
     */
    public abstract double getEnergyUsage(String... periods);
    
    // Additional varargs method
    /**
     * Calculate average power consumption across time periods.
     */
    public double calculateAveragePower(int... wattages) {
        if (wattages.length == 0) return 0.0;
        int sum = 0;
        for (int w : wattages) {
            sum += w;
        }
        return (double) sum / wattages.length;
    }
    
    @Override
    public void logAction(String action, String details) {
        String timestamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = String.format("[%s] Device '%s' (%s): %s - %s",
            timestamp, this.name, this.deviceId, action, details);
        actionLog.add(logEntry);
    }
    
    @Override
    public String getActionLog() {
        StringBuilder sb = new StringBuilder();
        for (String entry : actionLog) {
            sb.append(entry).append("\n");
        }
        return sb.toString();
    }
    
    @Override
    public abstract void controlDevice(String command, String value);
    
    @Override
    public String getStatus() {
        return String.format("[%s] %s - Status: %s, Power: %.2f W",
            deviceId, name, status ? "ON" : "OFF", powerUsage);
    }
    
    // Getters and setters
    public String getDeviceId() {
        return deviceId;
    }
    
    public String getName() {
        return name;
    }
    
    public boolean isOn() {
        return status;
    }
    
    public double getPowerUsage() {
        return powerUsage;
    }
    
    public void setPowerUsage(double powerUsage) {
        this.powerUsage = powerUsage;
    }
}
