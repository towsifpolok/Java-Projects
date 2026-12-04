

import javax.swing.JOptionPane;
import java.util.Scanner;

public class MethodV2 {
	public static void main(String[] args){
   
   int userChoice = 0;

   JOptionPane.showMessageDialog(null, "Welcome to Language120");
   
   userChoice = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose a language \n 1 - Farsi \n 2 - Portugeuse \n 3 - Arabic"));

   //invoke a method
   hello(userChoice);

   JOptionPane.showMessageDialog(null, "Thank you for using Language120");




     
	}//end of main()
   //this is where I can write my methods 
   public static void hello(int choice) 
   { 
      
      
      if(choice == 1)
         JOptionPane.showMessageDialog(null, "SALOM");
      else if(choice == 2)
         JOptionPane.showMessageDialog(null, "OLA");
      else
         JOptionPane.showMessageDialog(null, "AHLAN");
      
   }//end of method 
   
}//end of pgm 