import java.util.HashMap;
import java.util.Map;

public class Run {

    private static Map<Integer, Customer> customerCache = new HashMap<>();
    private static Map<Integer, Staff> staffCache = new HashMap<>();
    public static void main(String[] args){

        // Initialize the CustomerList and StaffList
        CustomerList customerList = new CustomerList();
        customerCache = customerList.readFile();

        for(Customer customer : customerCache.values()) {
            CustomerCache.addCustomerToCache(customer);
        }

        // Initialize the StaffList
        StaffList staffList = new StaffList();
        staffCache = staffList.readFile();

        for(Staff staff : staffCache.values()) {
            StaffCache.addStaffToCache(staff);
        }

        LoggingSystem.initializeNewLog();

        // Start the login screen
        Login login = new Login();

        LoggingSystem.endLog();

    }
    
}
