

import javax.swing.JOptionPane;
import java.util.Random;
import java.util.Scanner;

public class WhileEx2 {

	public static void main(String[] args){
     
   Scanner s1 = new Scanner(System.in);
   
   final int PRICE = 2;//this is a constant 
   double balance = 0.0;
   double amount = 0.0;
   
   balance = Double.parseDouble(JOptionPane.showInputDialog(null, "Insert money"));
    
   while(balance < PRICE)
   {
      amount = Double.parseDouble(JOptionPane.showInputDialog(null, "Insert MORE money"));
      balance = balance + amount;
   }
     
   System.out.println(">>>>>> VENDING PRODUCT >>>>>");
   
   
	}//end of main()
}//end of pgm 