import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class HighValArray {
	public static void main(String[] args){
    
   int[] sale = {23500, 34200, 27300, 43100, 29400}; //this would work with any amount with any numbers
   int highVal = sale[0];
   
   for(int i = 0; i < sale.length; i++)
   {
      if(sale[i] > highVal)
         highVal = sale[i];
   }
   
   System.out.println("The highest sale amount is $" + highVal);
    
    }//end of main
  }//end of pgm