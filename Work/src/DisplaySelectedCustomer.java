import java.io.*;
import java.util.Scanner;

public class DisplaySelectedCustomer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get ID to search for
        System.out.print("Enter customer ID to search: ");
        String searchId = input.nextLine().trim();

        File file = new File("customers.txt");

        if (!file.exists()) {
            System.out.println("Error: customers.txt not found!");
            return;
        }

        boolean found = false;

        try (Scanner fileScanner = new Scanner(file)) {

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                String id = parts[0];

                // Check if this is the customer we're looking for
                if (id.equals(searchId)) {
                    System.out.println("\n=== CUSTOMER FOUND ===");
                    System.out.println("ID: " + parts[0]);
                    System.out.println("First Name: " + parts[1]);
                    System.out.println("Last Name: " + parts[2]);
                    System.out.println("Balance Owed: $" + parts[3]);
                    found = true;
                    break; // Stop searching once found
                }
            }

            // If the program went through entire file and didn't find it
            if (!found) {
                System.out.println("\nCustomer with ID " + searchId + " not found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        input.close();
    }
}