
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Login {

    private Scanner scanner = new Scanner(System.in);

    public Login(){

        LoginScreen();

    }

    public void LoginScreen(){

        boolean loop = true;

        System.out.println("Welcome to the Bank System");
        
        while(loop){
            System.out.println("Please login to continue or set up a new account\n");
            System.out.println("Select an option by number:\n");

            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("> ");

            try{
                int choice = scanner.nextInt();

                switch(choice){
                    case 1:
                        userLogin();  // Call login method
                        break;
                    case 2:
                        System.out.println("Exiting...");
                        loop = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch(InputMismatchException e){
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }

        }


        }

    private void userLogin(){
        boolean loop = true;
        
        while(loop){
            System.out.println("Please select your account type:\n");
            System.out.println("1. Customer");
            System.out.println("2. Staff");
            System.out.println("3. Back");

            int choice = scanner.nextInt();

            try{

            switch(choice){
                case 1:
                    customerLogin();  // Call customer login method
                    break;
                case 2:
                    staffLogin();  // Call staff login method
                    break;
                case 3:
                    loop = false;  // Exit the login process
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
          } catch(InputMismatchException e){
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }
    }

    private void customerLogin(){

        boolean loop = true;

        System.out.println("Please enter your login details:");
        System.out.println("type 'exit' to return to the menu");

        try{
            while(loop){
                System.out.print("Enter your username(type 'exit' to return to the menu): ");
                String username = scanner.next();

            if(username.equalsIgnoreCase("exit")){
                loop = false;
                return; // Exit the login process
            }


            System.out.print("Enter your password(type 'exit' to return to the menu): ");
            String password = scanner.next();

            if(password.equalsIgnoreCase("exit")){
                loop = false;
                return; // Exit the login process
            }

            boolean found = false;

            Map<Integer, Customer> customers = CustomerCache.getAllCustomersFromCache();

            for(Customer customer : customers.values()){
                if(customer.getUsername().equals(username) && customer.getPassword().equals(password)){
                    found = true;

                    System.out.println("Login successful!\n");
                    CustomerMenu customerMenu = new CustomerMenu(customer);
                    customerMenu.displayMenu();  // go to the customer menu
                    break;
                }
            }

            if(!found){
                System.out.println("Login failed. Invalid username or password.");
            }

        }

        } catch(Exception e){
            System.out.println("An error occurred during Customer login:");
        }

    }

    private void staffLogin(){
        boolean loop = true;

        System.out.println("Please enter your login details:");
        System.out.println("type 'exit' to return to the menu");

        try{
            while(loop){
                System.out.print("Enter your username(type 'exit' to return to the menu): ");
                String username = scanner.next();

            if(username.equalsIgnoreCase("exit")){
                loop = false;
                return; // Exit the login process
            }


            System.out.print("Enter your password(type 'exit' to return to the menu): ");
            String password = scanner.next();

            if(password.equalsIgnoreCase("exit")){
                loop = false;
                return; // Exit the login process
            }

            boolean found = false;
            Map<Integer, Staff> staff = StaffCache.getAllStaffFromCache();

            for(Staff staffMember : staff.values()){
                if(staffMember.getUsername().equals(username) && staffMember.getPassword().equals(password)){
                    found = true;

                    System.out.println("Login successful!\n");
                    LoggingSystem.userLoginLog(staffMember.getId(), username);

                    switch(staffMember.getRole()){
                        case "Teller":
                            TellerMenu tellerMenu = new TellerMenu((Teller) staffMember);
                            tellerMenu.displayMenu();  // go to the teller menu
                            break;

                        case "Personal_Banker":
                            PersonalBankerMenu personalBankerMenu = new PersonalBankerMenu((PersonalBanker) staffMember);
                            personalBankerMenu.displayMenu();  // go to the personal banker menu
                            break;

                        case "Supervisor":
                            SupervisorMenu supervisorMenu = new SupervisorMenu((Supervisor) staffMember);
                            supervisorMenu.displayMenu();  // go to the supervisor menu
                            break;
                            
                        default:
                            System.out.println("Unknown role. Access denied.");
                    }
                    break;
                }
            }

            if(!found){
                System.out.println("Login failed. Invalid username or password.");
            }

        }

        } catch(Exception e){
            System.out.println("An error occurred during login: " + e.getMessage());
        }
    }

}

