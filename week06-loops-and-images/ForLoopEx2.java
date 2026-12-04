//practice do while loop - POST test
//Trivia questions 

import javax.swing.JOptionPane;
import java.util.Random;

public class ForLoopEx2 {

	public static void main(String[] args){ 
   
   int wAmt = 0;
   int numTimes = 0;
   
   wAmt = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter withdraw amount"));
   numTimes = wAmt/20; 
   
   for(int i = 0; i < numTimes; i++)
   {
      System.out.println("$$$$$$$$$$  20  $$$$$$$$$");
   }//end of for    
   
   System.out.println("Withdraw Transaction complete. $" + wAmt);
   
   
    
	}//end of main()
}//end of pgm 