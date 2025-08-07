public class Customer extends User {

    private int accountNumber;
    private double balance;
    private boolean active;

    public Customer(String username, String password, int id, int accountNumber, double balance) {
        super(username, password, id);

        this.accountNumber = accountNumber;
        this.balance = balance;

        activateAccount();
    }

    public void activateAccount() {
        this.active = true;
        
    }

    public void deactivateAccount() {
        this.active = false;
        
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        if(active){
            return true;
        }
        return false;
    }

    public void withdraw(double amount){
        balance -= amount;
        
        
    }

    public void deposit(double amount){
        balance += amount;
    }

}
