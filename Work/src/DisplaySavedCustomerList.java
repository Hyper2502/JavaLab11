import java.io.*;
import java.util.Scanner;

public class DisplaySavedCustomerList {
    public static void main(String[] args) {

        File file = new File("customers.txt");

        // Check if file exists
        if (!file.exists()) {
            System.out.println("Error: customers.txt not found!");
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {

            System.out.println("=== CUSTOMER RECORDS ===");
            System.out.printf("%-10s %-15s %-15s %s%n",
                    "ID", "First Name", "Last Name", "Balance");
            System.out.println("------------------------------------------------");

            // Read each line
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                // Skip empty lines
                if (line.trim().isEmpty()) continue;

                // Split by comma
                String[] parts = line.split(",");

                // Display formatted
                System.out.printf("%-10s %-15s %-15s $%s%n",
                        parts[0], parts[1], parts[2], parts[3]);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}