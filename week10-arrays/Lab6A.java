
import java.util.Arrays;
import java.util.Scanner;

public class Lab6A {
    public static void main(String[] args) {
        // Assuming you have an array of license numbers called "license"
        String[] license = {"gos1290", "livin90", "king01", "try7897", "luck777"};

        // for loop to show the data
        for(int i = 0; i < 1; i++)
      {
         System.out.println(java.util.Arrays.toString(license));
      } 

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your license number: ");
        String userIn = scanner.nextLine(); 

        // Sorting the array
        Arrays.sort(license);

        // Performing binary search
        int index = Arrays.binarySearch(license, userIn);

        if (index >= 0) {
            System.out.println("FOUND " + userIn);
        } else {
            System.out.println("NOT FOUND");
        }
        
        // Closing the scanner
        scanner.close();
        
    }//end of main
}//end of pgm
