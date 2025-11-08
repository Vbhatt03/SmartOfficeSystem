package smartoffice.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Requirement #11: I/O Operations - File handling for logs
/**
 * Utility class for logging system actions to files.
 */
public class FileLogger {
    
    private static final String LOG_FILE = "activity_log.txt";
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Write log entry to activity_log.txt file.
     * @param logMessage The message to log
     */
    public static void log(String logMessage) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            String timestamp = LocalDateTime.now().format(FORMATTER);
            String fullLog = String.format("[%s] %s\n", timestamp, logMessage);
            fw.write(fullLog);
            fw.flush();
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }
    
    /**
     * Write multiple log entries at once.
     * @param entries Multiple log messages
     */
    public static void logMultiple(String... entries) {
        for (String entry : entries) {
            log(entry);
        }
    }
    
    /**
     * Clear the log file.
     */
    public static void clearLog() {
        try (FileWriter fw = new FileWriter(LOG_FILE, false)) {
            fw.write("=== Activity Log Initialized ===\n");
            fw.flush();
        } catch (IOException e) {
            System.err.println("Error clearing log file: " + e.getMessage());
        }
    }
}
