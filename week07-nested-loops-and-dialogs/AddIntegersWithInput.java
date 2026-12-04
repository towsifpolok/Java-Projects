import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AddIntegersWithInput {
    public static void main(String[] args) {
        // Prompt the user for the delivery date
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the desired delivery date (MM/dd/yyyy): ");
        String userInput = scanner.nextLine();

        // Define the format for the date
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

        try {
            // Parse the user input to a Date object
            Date deliveryDate = dateFormat.parse(userInput);

            // Define the fixed delivery date (February 2nd, 2024)
            Date fixedDeliveryDate = dateFormat.parse("02/02/2024");

            // Calculate the difference in days
            long differenceInMilliseconds = deliveryDate.getTime() - fixedDeliveryDate.getTime();
            long differenceInDays = differenceInMilliseconds / (24 * 60 * 60 * 1000);

            // Display the result
            System.out.println("It will take " + differenceInDays + " days for the car to arrive.");

        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use MM/dd/yyyy.");
        } finally {
            // Close the scanner
            scanner.close();
        }
    }
}
