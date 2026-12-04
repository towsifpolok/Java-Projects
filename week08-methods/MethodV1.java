

import javax.swing.JOptionPane;
import java.util.Scanner;

public class MethodV1 {
	public static void main(String[] args){

   JOptionPane.showMessageDialog(null, "Welcome to Language120");
   
   //invoke a method
   hello();

   JOptionPane.showMessageDialog(null, "Thank you for using Language120");




     
	}//end of main()
   //this is where I can write my methods 
   public static void hello() 
   { 
      int choice =0;
      
      choice = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose a language \n 1 - Farsi \n 2 - Portugeuse \n 3 - Arabic"));
      
      if(choice == 1)
         JOptionPane.showMessageDialog(null, "SALOM");
      else if(choice == 2)
         JOptionPane.showMessageDialog(null, "OLA");
      else
         JOptionPane.showMessageDialog(null, "AHLAN");
      
   }//end of method 
   
}//end of pgm 