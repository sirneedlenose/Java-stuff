import java.util.HashMap;
import java.util.Map;


public class CustomerCache {

    private static final Map<Integer, Customer> customerCache = new HashMap<>();

    public static void addCustomerToCache(Customer customer) {
        customerCache.put(customer.getId(), customer);
    }

    public static Customer getCustomerFromCache(int id) {
        return customerCache.get(id);
    }

    public static void removeCustomerFromCache(int id) {
        customerCache.remove(id);
    }

    public static Map<Integer, Customer> getAllCustomersFromCache() {
        return new HashMap<>(customerCache);
    }

}
