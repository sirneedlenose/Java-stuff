public abstract class Staff extends User{

    private String role;
    private boolean employmentStatus;

    public Staff(String username, String password, int id, String role){
        super(username, password, id);
        this.role = role;
        this.employmentStatus = true; // Default to employed
    }

    public void getUserDetails() {
        super.getUserDetails();
    }

    public String getRole() {
        return role;
    }

    public boolean isEmployed() {
        return employmentStatus;
    }

    public void terminateEmployment() {
        this.employmentStatus = false;
        System.out.println("Employment terminated.");
    }

}
