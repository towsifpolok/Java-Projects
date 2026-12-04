import java.util.Arrays;
import java.util.Scanner;

public class ArraySearchExample {
    public static void main(String[] args) {
        // Assuming you have an array of license numbers called "license"
        String[] license = {"gos1290", "livin90", "king01", "try7897", "luck777"};

        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your license number: ");
        String userIn = scanner.nextLine(); // Read the license number from the user

        // Sort the "license" array (if it's not already sorted)
        Arrays.sort(license);

        int index = findLicenseIndex(license, userIn);

        if (index >= 0) {
            System.out.println("License found at index " + index);
        } else {
            System.out.println("License not found");
        }

        // Display the contents of the array using a for loop
        System.out.println("License numbers in the array:");
        for (String licenseNumber : license) {
            System.out.println(licenseNumber);
        }

        // Close the scanner when you're done with it
        scanner.close();
    }

    // Method to perform binary search and return the index
    public static int findLicenseIndex(String[] license, String userIn) {
        return Arrays.binarySearch(license, userIn);
    }
}
