import java.util.HashMap;
import java.util.Map;

public class StaffCache {

    private static final Map<Integer, Staff> staffCache = new HashMap<>();

    public static void addStaffToCache(Staff staff) {
        staffCache.put(staff.getId(), staff);
    }

    public static Staff getStaffFromCache(int id) {
        return staffCache.get(id);
    }

    public static void removeStaffFromCache(int id) {
        staffCache.remove(id);
    }

    public static Map<Integer, Staff> getAllStaffFromCache() {
        return new HashMap<>(staffCache);
    }

}
