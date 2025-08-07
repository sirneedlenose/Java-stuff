import java.util.Scanner;

public class TellerMenu {

    private Teller teller;
    private Scanner scanner = new Scanner(System.in);


    public TellerMenu(Teller teller){
        this.teller = teller;
    }

    public void displayMenu() {
        boolean loop = true;

        while(loop) {
            System.out.println("Welcome, " + teller.getUsername() + "!");
            System.out.println("Please select an option:");
            System.out.println("1. View Account Details");
            System.out.println("2. Process Transaction");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    teller.getTellerDetails();
                    break;
                case 2:
                    System.out.println("Under construction: Process Transaction feature.");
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
