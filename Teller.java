public class Teller extends Staff {

    public Teller(String username, String password, int id, String role) {
        super(username, password, id, role);
    }

    public void getTellerDetails(){
        this.getUserDetails();
        System.out.println("Role: " + this.getRole());
        System.out.println("Employment Status: " + (this.isEmployed() ? "Employed" : "Not Employed"));
    }

    
    
}
