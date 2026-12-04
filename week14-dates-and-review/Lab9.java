import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Lab9 {
    public static void main(String[] args) {
        // Invoke the calcBirth method
        calcBirth();
    }

    // Method to calculate days alive and determine the day of the week
    private static void calcBirth() {
        Scanner scanner = new Scanner(System.in);

        // Get the user's date of birth
        System.out.print("Enter your date of birth (yyyy mm dd): ");
        int year = scanner.nextInt();
        int month = scanner.nextInt();
        int day = scanner.nextInt();

        // Construct the birth date
        LocalDate birthDate = LocalDate.of(year, month, day);

        // Calculate the exact number of days the user has been alive
        long daysAlive = birthDate.until(LocalDate.now()).getDays();

        // Output the answer
        System.out.println("You have been alive for " + daysAlive + " days.");

        // Determine the day of the week the user was born
        String dayOfWeek = getDayOfWeek(birthDate);

        // Output the day of the week
        System.out.println("You were born on a " + dayOfWeek + ".");

        scanner.close();
    }

    // Method to get the day of the week as a string
    private static String getDayOfWeek(LocalDate date) {
        // Get the day of the week as an enum
        java.time.DayOfWeek dayOfWeekEnum = date.getDayOfWeek();

        // Convert the enum to a string representation
        return dayOfWeekEnum.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }
}

