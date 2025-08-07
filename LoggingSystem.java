import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class LoggingSystem {

    private static LocalDateTime currentTime = LocalDateTime.now();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
    private static String logFilePath = "BankSystem.log";

    private static void log(String logEntry) {
        
        try (FileWriter writer = new FileWriter(logFilePath, true);
             BufferedWriter bw = new BufferedWriter(writer);
             PrintWriter out = new PrintWriter(bw)) {
                out.println(logEntry);

        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }

    public static void userLoginLog(int id,String username) {
        String timestamp = currentTime.format(formatter);
        String logEntry = timestamp + " - User Login: ID=" + id + ", Username=" + username;
        log(logEntry);
    }

    public static void userLogoutLog(int id, String username) {
        String timestamp = currentTime.format(formatter);
        String logEntry = timestamp + " - User Logout: ID=" + id + ", Username=" + username;
        log(logEntry);
    }

    public static void terminateStaffLog(int staffId, String username) {
        String timestamp = currentTime.format(formatter);
        String logEntry = timestamp + " - Staff Termination: ID=" + staffId + ", Username=" + username;
        log(logEntry);
    }

    public static void initializeNewLog(){
        try (FileWriter writer = new FileWriter(logFilePath, false)) {
            // Clear the log file
            writer.write("");
        } catch (IOException e) {
            System.err.println("Error initializing log file: " + e.getMessage());
        }
        
        String timestamp = currentTime.format(formatter);
        String logEntry = timestamp + " - Log initialized.";

        log(logEntry);
    }

    public static void endLog(){
        String timestamp = currentTime.format(formatter);
        String logEntry = timestamp + " - Log ended.";
        log(logEntry);
    }
}
