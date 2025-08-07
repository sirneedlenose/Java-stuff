public abstract class User {

    private String username;
    private String password;
    private int id;

    public User(String username, String password, int id) {
        this.username = username;
        this.password = password;
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getId() {
        return id;
    }

    public void getUserDetails() {
        System.out.println("User ID: " + id);
        System.out.println("Username: " + username);
        System.out.print("Password: ");

        for(int i =0; i < password.length(); i++){
            System.out.print("*");
        }
        System.out.println();
    }

}
