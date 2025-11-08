package smartoffice.devices;

// Requirement #6: Hierarchical Inheritance - SmartDevice -> SmartBlind
/**
 * Smart blinds device with position control.
 */
public class SmartBlind extends SmartDevice {
    
    private int position; // 0-100 (0=closed, 100=open)
    
    // Requirement #10: Overloaded Constructors
    public SmartBlind() {
        super();
        this.position = 50;
    }
    
    public SmartBlind(String deviceId, String name) {
        super(deviceId, name, 20.0); // Default 20W
        this.position = 50;
    }
    
    public SmartBlind(String deviceId, String name, int initialPosition) {
        super(deviceId, name, 20.0);
        this.position = Math.max(0, Math.min(100, initialPosition));
    }
    
    @Override
    public void controlDevice(String command, String value) {
        if (command.equalsIgnoreCase("POSITION")) {
            int pos = Integer.parseInt(value);
            if (pos >= 0 && pos <= 100) {
                this.position = pos;
                this.status = (pos > 0 && pos < 100);
                logAction("POSITION_ADJUST", "Blind position set to " + pos + "%");
            }
        } else if (command.equalsIgnoreCase("OPEN")) {
            this.position = 100;
            this.status = true;
            logAction("BLIND_OPEN", "Blinds fully opened");
        } else if (command.equalsIgnoreCase("CLOSE")) {
            this.position = 0;
            this.status = true;
            logAction("BLIND_CLOSE", "Blinds fully closed");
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
        return super.getStatus() + String.format(", Position: %d%% (%s)",
            position, position == 0 ? "Closed" : position == 100 ? "Open" : "Partial");
    }
    
    public int getPosition() {
        return position;
    }
}
