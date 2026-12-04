//practice the switch/case structure 
//Say hello in 1 of 4 languages 

import java.util.Scanner;
import javax.swing.JOptionPane;

public class SwitchEx2 {

	public static void main(String[] args){

   JOptionPane.showMessageDialog(null, "Welcome to Languages of the World!");
   
   int answerYN = 0; 
   
   //0 - yes
   //1 - no 
   //2 - cancel
   //-1 - X
   
   answerYN = JOptionPane.showConfirmDialog(null, "Do you speak any foreign languages?");
   System.out.println(answerYN);
   //display a menu of choices
   char lang = ' ';
   
   Scanner scan1 = new Scanner(System.in);
  
   
   System.out.println("Choose a language :  \n"
                       + "F - French    \n"
                       + "G - German   \n"
                       + "S - Spanish   \n"
                       + "K - Korean    \n");
   
   //scan CHAR data into a variable           
   lang = scan1.next().charAt(0);
   
   //convert char data to uppercase
   lang = Character.toUpperCase(lang);
   
   switch (lang)
   {
   case 'F':
      JOptionPane.showMessageDialog(null, "BONJOUR");
      break;
   case 'G':
      JOptionPane.showMessageDialog(null, "GUTEN TAG");
      break;
   case 'S':
      JOptionPane.showMessageDialog(null, "BUNENOS DIAS");
      break;
      
    default :
      JOptionPane.showMessageDialog(null, "ANNYEONGHASEYO"); 
 
 
   }//end of switch 
    
    
	}//end of main
}//end of the pgm