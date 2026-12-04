import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class NewTaxArray {
	public static void main(String[] args){
    
   double[] sale = {50000, 60000, 70000, 80000, 90000};
   double[] tax = new double[sale.length];
   final double TAXRATE = 0.0415;

   
   System.out.println(java.util.Arrays.toString(sale));
   System.out.println(java.util.Arrays.toString(tax));
     
   for(int i = 0; i < sale.length; i++)
   {
      tax[i] = sale[i] * TAXRATE; 
      System.out.println(tax[i]);
      System.out.println("Purchase total including VA state tax $" + (sale[i] + tax[i]));
   }
   
    
    }//end of main
  }//end of pgm