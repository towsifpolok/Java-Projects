import javax.swing.JOptionPane;
import java.util.Scanner;

public class Travel1 {

	public static void main(String[] args){ 
   
      System.out.println("Welcome to your travel 120 companion");
     
      Scanner scan1 = new Scanner(System.in);
      
      int miles = 0;
      double km = 0.0;
      
      System.out.println("Enter the number of miles for this trip");
      
      miles = scan1.nextInt();
      
      //invoke this method
      km = distanceConverter(miles);
      
      JOptionPane.showMessageDialog(null, "That converts to : " + km + " kilometers");
      
    }//end of main
    //you can write your methods here
    public static double distanceConverter(int miles1)
    {
      double km1 = 0.0;
      
      km1 = miles1 * 1.609;  
      
      return km1;
    }//end of method
    
}//end of pgm