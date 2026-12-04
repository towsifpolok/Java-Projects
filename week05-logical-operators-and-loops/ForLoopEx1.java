//practice for loop - counting
//Output a specific number of coupons to the user

import javax.swing.JOptionPane;
import java.util.Random;

public class ForLoopEx1 {

	public static void main(String[] args){
   
   int numTimes = 0;
   
   numTimes = Integer.parseInt(JOptionPane.showInputDialog(null, "How many coupons do you want?"));   
   
   for(int i = 0; i < numTimes; i++ )
   {
      System.out.println("********************************");
      System.out.println("****  20% Student Discount *****");
      System.out.println("********************************");
      System.out.println("--------------------------------");
   }
   
  	}//end of main()
}//end of pgm 