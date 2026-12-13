import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "contacts.csv";

    public static void main(String[] args) {
        ContactDirectory directory = new ContactDirectory();
        directory.loadFromFile(FILE_NAME);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Category (e.g., Family, College, Work): ");
                    String category = scanner.nextLine();

                    if (directory.addContact(name, phone, category)) {
                        System.out.println("Contact added successfully.");
                    }
                    break;

                case "2":
                    directory.displayAll();
                    break;

                case "3":
                    System.out.print("Enter name, phone, or category to search: ");
                    String keyword = scanner.nextLine();
                    directory.searchByKeyword(keyword);
                    break;

                case "4":
                    directory.displaySortedByName();
                    break;

                case "5":
                    System.out.print("Enter Contact ID to delete: ");
                    String idInput = scanner.nextLine().trim();
                    try {
                        int id = Integer.parseInt(idInput);
                        if (directory.deleteById(id)) {
                            System.out.println("Contact deleted.");
                        } else {
                            System.out.println("Contact ID not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid numeric ID.");
                    }
                    break;

                case "6":
                    directory.saveToFile(FILE_NAME);
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Dynamic Contact Directory ===");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. View Sorted by Name (A-Z)");
        System.out.println("5. Delete Contact by ID");
        System.out.println("6. Save & Exit");
    }
}