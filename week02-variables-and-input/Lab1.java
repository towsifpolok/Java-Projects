import java.util.Scanner;
import javax.swing.JOptionPane;


public class Lab1 {

	public static void main(String[] args){

  
    //declare variables
     String city = null;
    int ftemp = 0;
    double ctemp = 0;
    
    //create scanner object tool
    Scanner scan1 = new Scanner(System.in);
  
      System.out.println("Welcome to Weather Calculator! I will convert your city's temperature from fahrenheit to celcius.");
      
     System.out.println("What city are you in");
      city = scan1.nextLine(); 
      
     System.out.println("What is the temperature of your city in fahrenheit");
      ftemp = scan1.nextInt();
      
      ctemp = (ftemp-32)*.5555555;
      //convert city name to UPPERCASE
      city = city.toUpperCase();
      System.out.println(city);
      
      //output a message using a message dialog box 
      JOptionPane.showMessageDialog(null,"The temperature in "+ city+" today is "+ ftemp+" Degrees in Fahrenheit and "+ ctemp + " Degrees celcius");


	
	}//end of main method 
}//end of the pgm 