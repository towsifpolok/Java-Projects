
import javax.swing.JOptionPane;
import java.util.Scanner;

public class depositArray {
	public static void main(String[] args){
    
   double total = 0.0;
   final int ARRAYSIZE = 7;
   double[] deposit = new double[ARRAYSIZE];
   String[] day = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
   
   Scanner s1 = new Scanner(System.in);
   
   System.out.println(java.util.Arrays.toString(deposit));
     
   for(int i = 0; i < deposit.length; i++)
   {
      System.out.println("Enter the deposit amount for " + day[i] );
      deposit[i] = s1.nextDouble();
      total = total + deposit[i];
      System.out.println(deposit[i]);
   }

   System.out.println("Total weekly deposits: $" + total);
   System.out.println("Average Daily Deposit : $" + (total/deposit.length));
   
   
   
   }///end of main
}//end of pgm

