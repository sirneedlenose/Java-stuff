public class PersonalBanker extends Staff{

    public PersonalBanker(String username, String password, int id, String role) {
        super(username, password, id, role);
    }

    public void getPersonalBankerDetails(){
        this.getUserDetails();
        System.out.println("Role: " + this.getRole());
        System.out.println("Employment Status: " + (this.isEmployed() ? "Employed" : "Not Employed"));
    }
    
}
