import java.util.Scanner;
import java.util.InputMismatchException;

public class SupervisorMenu {

    private Supervisor supervisor;
    private Scanner scanner = new Scanner(System.in);

    public SupervisorMenu(Supervisor supervisor) {
        this.supervisor = supervisor;
    }

    public void displayMenu() {
        boolean loop = true;
        while(loop){
            System.out.println("Welcome, " + supervisor.getUsername() + "!");
            
            System.out.println("Please select an option:");
            System.out.println("1. View Account Details");
            System.out.println("2. Manage Staff Accounts");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    supervisor.getSupervisorDetails();
                    break;
                case 2:
                    manageStaffAccounts();
                    break;
                case 3:
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

       
    }

    private void manageStaffAccounts(){

        boolean loop = true;

        while(loop){
            System.out.println("Please select an option:\n");
            System.out.println("1. View Staff Accounts");
            System.out.println("2. Terminate Staff Employment");
            System.out.println("3. Add New Staff Member");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();

            try{
                switch(choice){
                    case 1:
                        supervisor.viewStaffAccounts();
                        break;
                    case 2:
                        terminateStaffEmployment();
                        break;
                    case 3:
                        addNewStaffMember();
                        break;
                    case 4:
                        loop = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            }catch(InputMismatchException e){
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
                continue; // Skip to the next iteration
            }
        }

    }

    private void terminateStaffEmployment(){
        boolean loop = true;
        while(loop){
            System.out.println("Enter the ID of the staff member to terminate (or type 'exit' to return): ");
            String input = scanner.next();

            if(input.equalsIgnoreCase("exit")){
                loop = false;
                continue;
            }

            try{
                int staffId = Integer.parseInt(input);
                
                if(staffId == supervisor.getId()) {
                    System.out.println("You cannot terminate your own employment.");
                    continue;
                }else{
                    supervisor.terminateStaff(staffId);
                    loop = false; // Exit after successful termination
                }

            }catch(NumberFormatException e){
                System.out.println("Invalid ID format. Please enter a valid number.");
            }
        }

    }
    
    private void addNewStaffMember(){
        boolean loop = true;
        while(loop){
            System.out.println("Enter new staff member details:(type 'exit' to return)");
            System.out.print("ID: ");

            String input = scanner.next();

            if(input.equalsIgnoreCase("exit")){
                loop = false;
                continue;
            }

            try{
                int staffId = Integer.parseInt(input);
                System.out.println("Username: ");
                String username = scanner.next();
                System.out.println("Password: ");
                String password = scanner.next();
                System.out.println("Role:\n1.Teller\n2.Personal Banker\n3.Supervisor");
                int roleChoice = scanner.nextInt();

                String role;
                switch(roleChoice){
                    case 1:
                        role = "Teller";
                        break;
                    case 2:
                        role = "Personal_Banker";
                        break;
                    case 3:
                        role = "Supervisor";
                        break;
                    default:
                        System.out.println("Invalid role choice.");
                        continue;
                }

                supervisor.addStaff(staffId, username, password, role);
                loop = false;

            }catch(NumberFormatException e){
                System.out.println("Invalid ID format. Please enter a valid number.");
            }
        }

    }
    
}
