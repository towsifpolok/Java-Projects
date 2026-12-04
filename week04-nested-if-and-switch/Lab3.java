//usee INPUT dialog boxes 
//I - Day 
//P - swtich statements 
//O - special menu item and its price



import java.util.Scanner;
import javax.swing.JOptionPane;

public class Lab3 {

	public static void main(String[] args){
   
   int day = 0;
   double price = 0.0; 
   
   
   
   JOptionPane.showMessageDialog(null, "Welcome to Special Day of The Week");
   
   
   day = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the day of the week where Sunday=1, Monday=2, Tuesday=3, Wednesday=4, Thursday=5, Friday=6, Saturday= 7"));
   System.out.println(day);
  
   
   
   
   switch (day)
      {
      case 1 :
      price = 7.99;
         System.out.println("Sunday is Chicken Lomein for $" + price);
         break;
       case 2 :
       price = 10.99;
         System.out.println("Monday is Burger and Fries for $" + price);
         break;
       case 3 :
       price = 15.99;
         System.out.println("Tuesday is Pizza for $" + price);         
         break;
       case 4 :
       price = 13.99;
         System.out.println("Wednesday is Chicekn and Salad for $" + price);     
         break;
       case 5 :
       price = 8.99;
         System.out.println("Thursday is Fried Chicken for $" + price);   
         break;
       case 6 :
       price = 12.99 ;
         System.out.println("Friday is Lobster Tail for $" + price );
         break;
       case 7 :
       price = 10.99;
         System.out.println("Saturday is Steak and Cheese for $" + price );
         break;
        default:
         System.out.println("Please pick between 1-7");
         
                 
    
   }//end of lab3
   
   
         
	}//end of main
}//end of the pgm