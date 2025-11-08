package smartoffice.devices;

// Requirement #6: Hierarchical Inheritance - SmartDevice -> SmartLight
/**
 * Smart lighting device with brightness control.
 */
public class SmartLight extends SmartDevice {
    
    private int brightness; // 0-100%
    
    // Requirement #10: Overloaded Constructors
    public SmartLight() {
        super();
        this.brightness = 0;
    }
    
    public SmartLight(String deviceId, String name) {
        super(deviceId, name, 15.0); // Default 15W
        this.brightness = 0;
    }
    
    public SmartLight(String deviceId, String name, int brightness) {
        super(deviceId, name, calculatePowerForBrightness(brightness));
        this.brightness = brightness;
    }
    
    /**
     * Calculate power usage based on brightness.
     */
    private static double calculatePowerForBrightness(int brightness) {
        return 15.0 * (brightness / 100.0);
    }
    
    @Override
    public void controlDevice(String command, String value) {
        if (command.equalsIgnoreCase("BRIGHTNESS")) {
            int level = Integer.parseInt(value);
            if (level >= 0 && level <= 100) {
                this.brightness = level;
                this.powerUsage = calculatePowerForBrightness(brightness);
                if (brightness > 0) this.status = true;
                else this.status = false;
                logAction("BRIGHTNESS_ADJUST", "Brightness set to " + level + "%");
            }
        } else if (command.equalsIgnoreCase("ON")) {
            turnOn("Manual control");
            this.brightness = 100;
            this.powerUsage = 15.0;
        } else if (command.equalsIgnoreCase("OFF")) {
            turnOff("Manual control");
            this.brightness = 0;
            this.powerUsage = 0.0;
        }
    }
    
    @Override
    public double getEnergyUsage(String... periods) {
        // Requirement #14: Varargs implementation
        if (periods.length == 0) {
            return this.powerUsage;
        }
        // Simulate: 1 hour = 1 unit power consumption
        return this.powerUsage * periods.length;
    }
    
    @Override
    public String getStatus() {
        return super.getStatus() + String.format(", Brightness: %d%%", brightness);
    }
    
    public int getBrightness() {
        return brightness;
    }
}
