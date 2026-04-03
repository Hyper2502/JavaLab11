import java.io.*;
import java.util.Scanner;

public class WriteCustomerList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Use PrintWriter with FileWriter in append mode (true)
        try (PrintWriter writer = new PrintWriter(new FileWriter("customers.txt", true))) {

            String choice;
            do {
                // Collect customer data
                System.out.print("Enter ID number: ");
                String id = input.nextLine();

                System.out.print("Enter first name: ");
                String firstName = input.nextLine();

                System.out.print("Enter last name: ");
                String lastName = input.nextLine();

                System.out.print("Enter balance owed: ");
                String balance = input.nextLine();

                // Write to file (comma-separated format)
                writer.println(id + "," + firstName + "," + lastName + "," + balance);
                writer.flush(); // ensure data is written immediately

                System.out.print("Add another customer? (yes/no): ");
                choice = input.nextLine().toLowerCase();

            } while (choice.equals("yes") || choice.equals("y"));

            System.out.println("Records saved to customers.txt");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        input.close();
    }
}