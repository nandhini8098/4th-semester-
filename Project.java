import java.util.Scanner;
public class Project {
    private static String[] itemNames = new String[80];
    private static String[] itemDescriptions = new String[80];
    private static String[] itemCategories = new String[80];
    private static int[] itemQuantities = new int[80];
    private static int itemCount = 0;
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        printWelcome();
        boolean running = true;
        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    addItem();
                    break;
                case "2":
                    viewInventory();
                    break;
                case "3":
                    searchInventory();
                    break;
                case "4":
                    updateStockQuantity();
                    break;
                case "5":
                    running = false;
                    System.out.println("Thank you for using the Inventory Management System.");
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter 1, 2, 3, 4, or 5.\n");
            }
        }
        scanner.close();
    }
    private static void printWelcome() {
        System.out.println("======================================");
        System.out.println("   INVENTORY MANAGEMENT SYSTEM");
        System.out.println("======================================");
    }
    private static void displayMenu() {
        System.out.println("\nMAIN MENU");
        System.out.println("1. Add New Item");
        System.out.println("2. View All Inventory");
        System.out.println("3. Search Items");
        System.out.println("4. Update Stock Quantity");
        System.out.println("5. Exit");
        System.out.println("========================");
    }
    private static String addItem(String name, String category, int quantity) {
        if (itemCount >= 80) {
            return "Error: Inventory storage is full!";
        }
        itemNames[itemCount] = name;
        itemDescriptions[itemCount] = "No description provided";
        itemCategories[itemCount] = category;
        itemQuantities[itemCount] = quantity;
        itemCount++;
        return "Item added successfully!";
    }
    private static String addItem(String name, String description, String category, int quantity) {
        if (itemCount >= 80) {
            return "Error: Inventory storage is full!";
        }
        itemNames[itemCount] = name;
        itemDescriptions[itemCount] = description;
        itemCategories[itemCount] = category;
        itemQuantities[itemCount] = quantity;
        itemCount++;
        return "Item added successfully with description!";
    }
    private static void addItem() {
        System.out.println("\n--- Add New Inventory Item ---");
        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity;
        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity! Setting to 0.");
            quantity = 0;
        }
        System.out.print("Enter Description (or press Enter to skip): ");
        String description = scanner.nextLine();
        String result;
        if (description.isEmpty()) {
            result = addItem(name, category, quantity);
        } else {
            result = addItem(name, description, category, quantity);
        }
        System.out.println("\n" + result + "\n");
    }
    private static void viewInventory() {
        System.out.println("\n--- Current Inventory List ---");
        if (itemCount == 0) {
            System.out.println("Inventory is empty!\n");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(
                    (i + 1) + ". " +
                    itemNames[i] + " | " +
                    "Category: " + itemCategories[i] + " | " +
                    "Qty: " + itemQuantities[i]
            );
            if (!itemDescriptions[i].equals("No description provided")) {
                System.out.println("   Note: " + itemDescriptions[i]);
            }
        }
        System.out.println("\nTotal Unique Items: " + itemCount + "\n");
    }
    private static void searchInventory() {
        System.out.println("\n--- Search Inventory ---");
        System.out.print("Enter search keyword (name, category, or description): ");
        String keyword = scanner.nextLine().toLowerCase();
        System.out.println("\nSearch Results for '" + keyword + "':");
        int foundCount = 0;
        for (int i = 0; i < itemCount; i++) {
            if (itemNames[i].toLowerCase().contains(keyword) ||
                itemDescriptions[i].toLowerCase().contains(keyword) ||
                itemCategories[i].toLowerCase().contains(keyword)) {
                System.out.println(
                        (i + 1) + ". [" + itemCategories[i] + "] " +
                        itemNames[i] + " - Stock: " + itemQuantities[i]
                );
                foundCount++;
            }
        }
        if (foundCount == 0) {
            System.out.println("No items found matching '" + keyword + "'");
        } else {
            System.out.println("\nFound " + foundCount + " item(s)");
        }
    }
    private static void updateStockQuantity() {
        System.out.println("\n--- Update Stock Level ---");
        if (itemCount == 0) {
            System.out.println("No items in inventory to update!\n");
            return;
        }
        viewInventory();
        System.out.print("Enter the item number to update: ");
        String input = scanner.nextLine();
        try {
            int itemIdx = Integer.parseInt(input) - 1;
            if (itemIdx < 0 || itemIdx >= itemCount) {
                System.out.println("Invalid item number!\n");
                return;
            }
            System.out.print("Enter the NEW quantity for " + itemNames[itemIdx] + ": ");
            int newQty = Integer.parseInt(scanner.nextLine());
            if (newQty < 0) {
                System.out.println("Error: Quantity cannot be negative.");
                return;
            }
            itemQuantities[itemIdx] = newQty;
            System.out.println("Stock updated successfully!\n");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric value!\n");
        }
    }
}