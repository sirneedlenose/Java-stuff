import java.util.Map;


public class Supervisor extends Staff {

    public Supervisor(String username, String password, int id, String role) {
        super(username, password, id, role);
    }

    public void getSupervisorDetails(){
        this.getUserDetails();
        System.out.println("Role: " + this.getRole());
        System.out.println("Employment Status: " + (this.isEmployed() ? "Employed" : "Not Employed")+"\n");
    }

    public void viewStaffAccounts(){
        Map<Integer, Staff> staff = StaffCache.getAllStaffFromCache();

        if (staff.isEmpty()) {
            System.out.println("No staff accounts found.");

        } else {
            System.out.println("Staff Accounts:\n");

            for (Map.Entry<Integer, Staff> entry : staff.entrySet()) {

                if(entry.getKey() != this.getId()){
                    System.out.println("ID: " + entry.getKey() +"\n");
                    entry.getValue().getUserDetails();
                    System.out.println("-------------------------");
                }
            }
        }
    }

    public void terminateStaff(int staffId) {
        StaffList staffList = new StaffList();

            try {
                Map<Integer, Staff> staff = StaffCache.getAllStaffFromCache();

                if(staff.containsKey(staffId)){
                    StaffCache.removeStaffFromCache(staffId);

                    staffList = new StaffList();
                    staffList.removeStaff(staffId);

                } else {
                    System.out.println("No staff member found with ID: " + staffId);
                }
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format. Please enter a valid number.");
            }
        

    }

    public void addStaff(int staffId, String username, String password, String role){

        StaffList staffList = new StaffList();

        switch(role.toLowerCase()){
            case "teller":
                Staff teller = new Teller(username, password, staffId, role);
                StaffCache.addStaffToCache(teller);
                break;

            case "personal banker":
                Staff personalbanker = new PersonalBanker(username, password, staffId, role);
                StaffCache.addStaffToCache(personalbanker);
                break;

            case "supervisor":
                Staff supervisor = new Supervisor(username, password, staffId, role);
                StaffCache.addStaffToCache(supervisor);
                break;

            default:
                System.out.println("Invalid role. Staff not added.");
        }

        staffList.addStaff(staffId, username, password, role);



    }

}
