//practice while loop - PREtest 
//validate that user entered 1 - 12

import javax.swing.JOptionPane;
import java.util.Random;

public class WhileEx1 {

	public static void main(String[] args){
   
   int month = 1;
   
   month = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter your birth month 1 - 12"));
   
   while(month < 1 || month > 12)
   {
       month = Integer.parseInt(JOptionPane.showInputDialog(null, "ERROR - Must enter your birth month 1 - 12"));
   }
   
   
   
   
   
	}//end of main()
}//end of pgm 