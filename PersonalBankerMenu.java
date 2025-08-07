import java.util.Scanner;

public class PersonalBankerMenu {

    private PersonalBanker personalBanker;
    private Scanner scanner = new Scanner(System.in);


    public PersonalBankerMenu(PersonalBanker personalBanker) {
        this.personalBanker = personalBanker;
    }

    public void displayMenu() {
        boolean loop = true;

        while(loop) {
            System.out.println("Welcome, " + personalBanker.getUsername() + "!\n");
            System.out.println("Please select an option:");
            System.out.println("1. View Account Details");
            System.out.println("2. Manage Customer Accounts");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    personalBanker.getPersonalBankerDetails();
                    break;
                case 2:
                    System.out.println("Under construction: Manage Customer Accounts feature.");
                    break;
                case 3:
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

       
    }
    
}
