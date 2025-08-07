import java.util.*;

public class CustomerMenu {

    private Customer customer;
    private Scanner scanner = new Scanner(System.in);

    public CustomerMenu(Customer customer) {
        this.customer = customer;
        
    }

    public void displayMenu() {

        if(!customer.isActive()){
            System.out.println("Your account is not active.\nPlease contact support.");
            return;
        }

        boolean loop = true;


        System.out.println("Welcome, " + customer.getUsername());
        System.out.println("\nPlease select an option from the menu below by entering the corresponding number:\n");

        while(loop){

        System.out.println("1. View Account Details");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Check Account Status");
        System.out.println("6. Exit");

        int choice = scanner.nextInt();

        try{
          switch (choice) {
              case 1:
                  viewAccountDetails();
                  break;
              case 2:
                  depositMoney();
                  break;
              case 3:
                  withdrawMoney();
                  break;
              case 4:
                  checkBalance();
                  break;
              case 5:
                  checkAccountStatus();
                  break;
              case 6:
                  loop = false;
                  System.out.println("Exiting...");
                  break;
              default:
                  System.out.println("Invalid choice. Please try again.");
          }
        }catch(InputMismatchException e){
            System.out.println("Error: Invalid input. Please enter a number.");
            scanner.next(); // Clear the invalid input
            continue;
        }

    }
  }

  private void viewAccountDetails(){
      customer.getUserDetails();
      System.out.println("Account Number: " + customer.getAccountNumber());
      System.out.println("Balance: " + customer.getBalance());
      System.out.println("Account Active: " + (customer.isActive() ? "Yes" : "No"));
  }

  private void depositMoney(){
      boolean loop = true;

      while(loop){
      System.out.println("Enter amount to deposit");
      System.out.println("Limit: is up to $5,000");
      System.out.println("Type 'exit' to return to the menu");
      System.out.print("> ");

      String input = scanner.next();
        if(input.equalsIgnoreCase("exit")){
            loop = false;
            return;
        }

        try {
            double amount = Double.parseDouble(input);
            if (amount <= 5000 && amount > 0) {
                customer.deposit(amount);
                loop = false;

                System.out.println("Deposit successful! New balance: " + customer.getBalance()+ "\n");

                modifyBalanceCSV(customer, customer.getBalance()); // Update the CSV file with the new balance

            } else {
                System.out.println("Invalid deposit amount. Please enter a value between 0 and 5000.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.\n");
        }
      }
    }

    private void withdrawMoney(){
        boolean loop = true;

      while(loop){
      System.out.println("Enter amount to withdraw");
      System.out.println("Limit: is up to $5,000");
      System.out.println("Type 'exit' to return to the menu");
      System.out.print("> ");

      String input = scanner.next();
        if(input.equalsIgnoreCase("exit")){
            loop = false;
            return;
        }

        try {
            double amount = Double.parseDouble(input);
            if (amount <= 5000 && amount > 0 && amount <= customer.getBalance()) {
                customer.withdraw(amount);
                loop = false;

                System.out.println("Withdrawal successful! New balance: " + customer.getBalance()+ "\n");

                modifyBalanceCSV(customer, customer.getBalance()); // Update the CSV file with the new balance

            } else {
                System.out.println("Invalid withdrawal amount. Please enter a value between 0 and 5000, and less than or equal to your current balance.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.\n");
        }
      }
        
    }

    private void checkBalance(){
        System.out.println("Your current balance is: $" + customer.getBalance()+ "\n");
    }

    private void checkAccountStatus() {
        if (customer.isActive()) {
            System.out.println("Your account is active.");
        } else {
            System.out.println("Your account is not active. Please contact support.");
        }
    }

    private void modifyBalanceCSV(Customer customer, double newBalance) {
        CustomerList customerList = new CustomerList();
        customerList.modifyBalance(customer, newBalance);
    }
}
