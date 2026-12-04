

import javax.swing.JOptionPane;
import java.util.Scanner;

public class MethodV3 {
	public static void main(String[] args){
   
   int userChoice = 0;
   String word = null;

   JOptionPane.showMessageDialog(null, "Welcome to Language120");
  
   userChoice = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose a language \n 1 - Farsi \n 2 - Portugeuse \n 3 - Arabic"));

   //invoke a method
   word = hello(userChoice);
   JOptionPane.showMessageDialog(null, word);

   JOptionPane.showMessageDialog(null, "Thank you for using Language120");
     
	}//end of main()
   //this is where I can write my methods 
   public static String hello(int choice) 
   { 
      String word1 = null;
      
      if(choice == 1)
         word1 = "SALOM";
      else if(choice == 2)
         word1 = "OLA";
      else
         word1 = "AHLAN";
         
         return word1;
      
   }//end of method 
   
}//end of pgm 