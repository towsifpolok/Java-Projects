//Lab #8
//Name: Towsif
import java.util.Scanner;

public class Lab8 {

    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        
     while (true) {
            
      System.out.println("Create a password: ");
      String password = scanner.nextLine();
            
          if (password.trim().isEmpty()) {
                System.out.println("Error: Password is EMPTY. Please try again.");
                continue;
            }

          if (password.length() < 8) {
                System.out.println("ERROR: Password must be at least 8 characters long. Please try again.");
                continue;
            } else if (password.length() > 15) {
                System.out.println("ERROR: Password cannot be more than 15 characters long. Please try again.");
                continue;
            }
            
          if (password.contains("@")) {
                System.out.println("ERROR: Password cannot contain '@'. Please try again.");
                continue;
                }
          else if (password.contains(" ")) {
                System.out.println("ERROR: Password cannot contain spaces. Please try again.");
                continue;
            }
            break;
        }

        // Inform the user that the password is valid
        System.out.println("Thank you for creating your password!");

   
   
   
  }//end of main
  
  }//end of pgm 