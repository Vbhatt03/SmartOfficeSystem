package smartoffice.devices;

// Requirement #6: Hierarchical Inheritance - SmartDevice -> SmartAC
/**
 * Smart air conditioning device with temperature control.
 */
public class SmartAC extends SmartDevice {
    
    private int temperature; // in Celsius
    private static final int MIN_TEMP = 16;
    private static final int MAX_TEMP = 30;
    
    // Requirement #10: Overloaded Constructors
    public SmartAC() {
        super();
        this.temperature = 22;
    }
    
    public SmartAC(String deviceId, String name) {
        super(deviceId, name, 500.0); // Default 500W
        this.temperature = 22;
    }
    
    public SmartAC(String deviceId, String name, int temperature) {
        super(deviceId, name, 500.0);
        this.temperature = Math.max(MIN_TEMP, Math.min(MAX_TEMP, temperature));
    }
    
    @Override
    public void controlDevice(String command, String value) {
        if (command.equalsIgnoreCase("TEMPERATURE")) {
            int temp = Integer.parseInt(value);
            if (temp >= MIN_TEMP && temp <= MAX_TEMP) {
                this.temperature = temp;
                this.powerUsage = calculatePowerForTemperature(temp);
                this.status = true;
                logAction("TEMP_ADJUST", "Temperature set to " + temp + "°C");
            }
        } else if (command.equalsIgnoreCase("ON")) {
            turnOn("Manual control");
        } else if (command.equalsIgnoreCase("OFF")) {
            turnOff("Manual control");
        }
    }
    
    /**
     * Calculate power based on temperature deviation from normal (22°C).
     */
    private double calculatePowerForTemperature(int temp) {
        int deviation = Math.abs(temp - 22);
        return 500.0 + (deviation * 50.0); // Each degree costs 50W extra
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
        return super.getStatus() + String.format(", Temperature: %d°C", temperature);
    }
    
    public int getTemperature() {
        return temperature;
    }
}
