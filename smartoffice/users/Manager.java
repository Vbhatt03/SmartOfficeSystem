package smartoffice.users;

// Requirement #7: Inheritance - Manager user with limited control
/**
 * Manager user with control over team zone and devices.
 */
public class Manager extends User {
    
    private String teamName;
    
    // Requirement #10: Overloaded Constructors
    public Manager() {
        super();
        this.role = "MANAGER";
        this.teamName = "Default Team";
    }
    
    public Manager(String userId, String username, String password, String zone) {
        super(userId, username, password, zone);
        this.role = "MANAGER";
        this.teamName = zone + " Team";
    }
    
    public Manager(String userId, String username, String password, String zone, String teamName) {
        super(userId, username, password, zone);
        this.role = "MANAGER";
        this.teamName = teamName;
    }
    
    @Override
    public boolean canControlDevice(String deviceType) {
        // Managers can control devices within their team's zone
        // Including: ACs, lights, blinds, and projectors
        return deviceType.equalsIgnoreCase("SmartLight") ||
               deviceType.equalsIgnoreCase("SmartAC") ||
               deviceType.equalsIgnoreCase("SmartBlind") ||
               deviceType.equalsIgnoreCase("SmartProjector");
    }
    
    @Override
    public boolean canBookRoom(String roomType) {
        // Managers can book team rooms
        return roomType.equalsIgnoreCase("TeamRoom") ||
               roomType.equalsIgnoreCase("MeetingRoom");
    }
    
    @Override
    public boolean canGenerateReports() {
        // Managers can generate team reports
        return true;
    }
    
    /**
     * Assign device to team member.
     */
    public void assignDeviceToTeam(String deviceId) {
        logAction("DEVICE_ASSIGNED to team: " + deviceId);
    }
    
    /**
     * Generate team attendance report.
     */
    public void generateTeamReport() {
        logAction("TEAM_REPORT generated");
    }
    
    public String getTeamName() {
        return teamName;
    }
}
