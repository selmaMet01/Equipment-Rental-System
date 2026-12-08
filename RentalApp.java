import java.util.Scanner;

public class RentalApp {

    static Scanner scanner = new Scanner(System.in);

    static Equipment[] equipmentList = {
        new ElectronicEquipment("E01", "Digital Camera", 500.00),
        new ElectronicEquipment("E02", "Laptop", 700.00),
        new ElectronicEquipment("E03", "Projector", 400.00),
        new ElectronicEquipment("E04", "Bluetooth Speaker", 250.00),
        new PowerTool("E05", "Electric Drill", 200.00)
    };

    public static void main(String[] args) {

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

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewEquipment();
                    break;

                case 2:
                    rentEquipment();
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

    public static void viewEquipment() {

        System.out.println("\n========== EQUIPMENT INVENTORY ==========");

        System.out.printf("%-8s %-22s %-15s %-12s%n",
                "ID", "Equipment", "Daily Rate", "Status");

        for (Equipment item : equipmentList) {

            System.out.printf("%-8s %-22s PHP %-11.2f %-12s%n",
                item.getId(),
                item.getName(),
                item.getDailyRate(),
                item.getStatus());
        }

        System.out.println("=========================================");
    }

    public static void rentEquipment() {

        System.out.println("\n========== RENT EQUIPMENT ==========");

        System.out.print("Enter Equipment ID: ");
        String id = scanner.nextLine().trim();

        Equipment selectedEquipment = null;

        for (Equipment item : equipmentList) {

            if (item.getId().equalsIgnoreCase(id)) {
                selectedEquipment = item;
                break;
            }
        }

        if (selectedEquipment == null) {
            System.out.println("Equipment ID not found!");
            return;
        }

        if (!selectedEquipment.isAvailable()) {
            System.out.println("This equipment is currently rented and not available for rent.");
            return;
        }

        System.out.print("Enter number of rental days: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid number.");
            scanner.nextLine();
            return;
        }

        int days = scanner.nextInt();
        scanner.nextLine();

        if (days < 1) {
            System.out.println("Rental days must be at least 1.");
            return;
        }

        Rentable rentable = selectedEquipment;
        rentable.rent(days);

        System.out.println("\nEquipment successfully rented!");
        System.out.println("Equipment: " + selectedEquipment.getName());
        System.out.println("Days: " + days);
        System.out.println("Status: " + selectedEquipment.getStatus());
    }
}
