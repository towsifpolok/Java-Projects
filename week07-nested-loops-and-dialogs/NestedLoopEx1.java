//nested loop
//I - Your full name
//P - Validate name, count passengers, check them in, process multiple passengers 
// - Use Nested Loop
//O - You are now checked into this flight + a passenger number 
import javax.swing.JOptionPane;
import java.util.Scanner;

public class NestedLoopEx1 {
	public static void main(String[] args){
     
   String name = null;
   int count = 0; 
   int answerYN = 1; 
   
   JOptionPane.showMessageDialog(null, "Welcome aboard, Flight is ready for boarding");
   
   do{
      
   name = JOptionPane.showInputDialog(null, "Enter your full name"); 
      
   //validation loop
   while(name.isEmpty() )
   {
      name = JOptionPane.showInputDialog(null, "REQUIRED, Must enter your full name");
   }
   count++; 
   System.out.println("Passenger #" + count + " , You may now board the flight");
   answerYN = JOptionPane.showConfirmDialog(null, "Is there another passenger?");
   
   }while(answerYN == 0);  //end of do while 
      
   
	}//end of main()
}//end of pgm 