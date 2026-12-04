import java.util.Scanner;

public class RentalApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        do {

            System.out.println("\n==============================");
            System.out.println("       WELCOME TO SNAPRENT");
            System.out.println("==============================");
            System.out.println("[1] View Equipment");
            System.out.println("[2] Rent Equipment");
            System.out.println("[3] Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("View Equipment selected.");
                    break;

                case 2:
                    System.out.println("Rent Equipment selected.");
                    break;

                case 3:
                    System.out.println("Thank you for choosing SnapRent!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        scanner.close();
    }
}
