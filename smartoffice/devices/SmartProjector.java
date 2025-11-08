package smartoffice.devices;

// Requirement #6: Hierarchical Inheritance - SmartDevice -> SmartProjector
/**
 * Smart projector device with input source control.
 */
public class SmartProjector extends SmartDevice {
    
    private String inputSource; // HDMI, WiFi, USB
    private boolean lampActive;
    
    // Requirement #10: Overloaded Constructors
    public SmartProjector() {
        super();
        this.inputSource = "HDMI";
        this.lampActive = false;
    }
    
    public SmartProjector(String deviceId, String name) {
        super(deviceId, name, 300.0); // Default 300W when lamp on
        this.inputSource = "HDMI";
        this.lampActive = false;
    }
    
    public SmartProjector(String deviceId, String name, String inputSource) {
        super(deviceId, name, 300.0);
        this.inputSource = inputSource;
        this.lampActive = false;
    }
    
    @Override
    public void controlDevice(String command, String value) {
        if (command.equalsIgnoreCase("INPUT")) {
            this.inputSource = value.toUpperCase();
            logAction("INPUT_SWITCH", "Input switched to " + value);
        } else if (command.equalsIgnoreCase("LAMP")) {
            this.lampActive = Boolean.parseBoolean(value);
            this.powerUsage = lampActive ? 300.0 : 50.0; // Standby is 50W
            this.status = lampActive;
            logAction("LAMP_CONTROL", "Lamp " + (lampActive ? "activated" : "deactivated"));
        } else if (command.equalsIgnoreCase("ON")) {
            turnOn("Manual control");
            this.lampActive = true;
            this.powerUsage = 300.0;
        } else if (command.equalsIgnoreCase("OFF")) {
            turnOff("Manual control");
            this.lampActive = false;
            this.powerUsage = 0.0;
        }
    }
    
    @Override
    public double getEnergyUsage(String... periods) {
        // Requirement #14: Varargs implementation
        if (periods.length == 0) {
            return this.powerUsage;
        }
        return this.powerUsage * periods.length;
    }
    
    @Override
    public String getStatus() {
        return super.getStatus() + String.format(", Input: %s, Lamp: %s",
            inputSource, lampActive ? "ACTIVE" : "STANDBY");
    }
    
    public String getInputSource() {
        return inputSource;
    }
    
    public boolean isLampActive() {
        return lampActive;
    }
}
