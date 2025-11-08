package smartoffice.facilities;

import smartoffice.users.Employee;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Requirement #11: I/O Operations - File handling for attendance reports
/**
 * Attendance management system for tracking employee check-in/out.
 * Simulates RFID and facial recognition based check-in.
 */
public class AttendanceSystem {
    
    private Map<String, List<AttendanceRecord>> employeeRecords;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public AttendanceSystem() {
        this.employeeRecords = new HashMap<>();
    }
    
    /**
     * Simulate RFID check-in for employee.
     * Requirement #9: Overloaded Methods
     */
    public void checkInRFID(Employee employee) {
        checkIn(employee, "RFID");
    }
    
    /**
     * Simulate facial recognition check-in.
     */
    public void checkInFacial(Employee employee) {
        checkIn(employee, "Facial");
    }
    
    /**
     * Generic check-in method.
     */
    private void checkIn(Employee employee, String method) {
        String employeeId = employee.getEmployeeId();
        if (!employeeRecords.containsKey(employeeId)) {
            employeeRecords.put(employeeId, new ArrayList<>());
        }
        
        AttendanceRecord record = new AttendanceRecord(employee, method, true);
        employeeRecords.get(employeeId).add(record);
        employee.checkIn();
    }
    
    /**
     * Simulate RFID check-out for employee.
     * Requirement #9: Overloaded Methods
     */
    public void checkOutRFID(Employee employee) {
        checkOut(employee, "RFID");
    }
    
    /**
     * Simulate facial recognition check-out.
     */
    public void checkOutFacial(Employee employee) {
        checkOut(employee, "Facial");
    }
    
    /**
     * Generic check-out method.
     */
    private void checkOut(Employee employee, String method) {
        String employeeId = employee.getEmployeeId();
        if (!employeeRecords.containsKey(employeeId)) {
            employeeRecords.put(employeeId, new ArrayList<>());
        }
        
        AttendanceRecord record = new AttendanceRecord(employee, method, false);
        employeeRecords.get(employeeId).add(record);
        employee.checkOut();
    }
    
    /**
     * Generate daily attendance report.
     * Requirement #11: I/O Operations - File handling
     */
    public void generateDailyReport(LocalDate date) throws IOException {
        String filename = String.format("attendance_report_%s.txt", date);
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write("=== DAILY ATTENDANCE REPORT ===\n");
            fw.write("Date: " + date + "\n");
            fw.write("=====================================================\n\n");
            
            for (Map.Entry<String, List<AttendanceRecord>> entry : employeeRecords.entrySet()) {
                String empId = entry.getKey();
                List<AttendanceRecord> records = entry.getValue();
                
                // Filter records for the given date
                List<AttendanceRecord> dayRecords = new ArrayList<>();
                for (AttendanceRecord rec : records) {
                    if (rec.getTimestamp().toLocalDate().equals(date)) {
                        dayRecords.add(rec);
                    }
                }
                
                if (!dayRecords.isEmpty()) {
                    fw.write("Employee ID: " + empId + "\n");
                    for (AttendanceRecord rec : dayRecords) {
                        fw.write(rec.toString() + "\n");
                    }
                    fw.write("-----\n");
                }
            }
            fw.write("\nReport generated: " + LocalDateTime.now().format(formatter) + "\n");
        }
    }
    
    /**
     * Generate weekly attendance report.
     * Requirement #14: Varargs - Multiple days
     */
    public void generateWeeklyReport(LocalDate startDate, String... days) throws IOException {
        String filename = String.format("attendance_weekly_%s.txt", startDate);
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write("=== WEEKLY ATTENDANCE REPORT ===\n");
            fw.write("Starting: " + startDate + "\n");
            fw.write("Days included: " + days.length + "\n");
            fw.write("=====================================================\n\n");
            
            for (String day : days) {
                fw.write("Day: " + day + "\n");
            }
            
            for (Map.Entry<String, List<AttendanceRecord>> entry : employeeRecords.entrySet()) {
                fw.write("Employee: " + entry.getKey() + " - Records: " +
                        entry.getValue().size() + "\n");
            }
            
            fw.write("\nReport generated: " + LocalDateTime.now().format(formatter) + "\n");
        }
    }
    
    /**
     * Generate monthly attendance report.
     */
    public void generateMonthlyReport(int year, int month) throws IOException {
        String filename = String.format("attendance_monthly_%d_%02d.txt", year, month);
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write("=== MONTHLY ATTENDANCE REPORT ===\n");
            fw.write(String.format("Month: %02d/%d\n", month, year));
            fw.write("=====================================================\n\n");
            
            int totalRecords = 0;
            for (List<AttendanceRecord> records : employeeRecords.values()) {
                totalRecords += records.size();
            }
            
            fw.write("Total attendance records: " + totalRecords + "\n");
            fw.write("Total employees: " + employeeRecords.size() + "\n");
            fw.write("\nDetails:\n");
            
            for (Map.Entry<String, List<AttendanceRecord>> entry : employeeRecords.entrySet()) {
                fw.write("\nEmployee: " + entry.getKey() + "\n");
                int checkIns = 0, checkOuts = 0;
                for (AttendanceRecord rec : entry.getValue()) {
                    if (rec.isCheckIn()) checkIns++;
                    else checkOuts++;
                }
                fw.write("  Check-ins: " + checkIns + ", Check-outs: " + checkOuts + "\n");
            }
            
            fw.write("\nReport generated: " + LocalDateTime.now().format(formatter) + "\n");
        }
    }
    
    /**
     * Get attendance record for specific employee.
     */
    public List<AttendanceRecord> getEmployeeAttendance(String employeeId) {
        return employeeRecords.getOrDefault(employeeId, new ArrayList<>());
    }
    
    /**
     * Inner class representing a single attendance record.
     */
    private static class AttendanceRecord {
        private String employeeId;
        private String employeeName;
        private LocalDateTime timestamp;
        private boolean isCheckIn;
        private String method; // RFID or Facial
        
        public AttendanceRecord(Employee employee, String method, boolean isCheckIn) {
            this.employeeId = employee.getEmployeeId();
            this.employeeName = employee.getUsername();
            this.timestamp = LocalDateTime.now();
            this.isCheckIn = isCheckIn;
            this.method = method;
        }
        
        public LocalDateTime getTimestamp() {
            return timestamp;
        }
        
        public boolean isCheckIn() {
            return isCheckIn;
        }
        
        @Override
        public String toString() {
            return String.format("[%s] %s - %s via %s (%s)",
                timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                employeeName,
                isCheckIn ? "CHECK-IN" : "CHECK-OUT",
                method,
                employeeId);
        }
    }
}
