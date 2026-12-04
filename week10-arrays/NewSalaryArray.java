import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class NewSalaryArray {
	public static void main(String[] args){
    
   double[] salary = {50000, 60000, 70000, 80000, 90000};
   final double RAISEPERCENT = 1.07;
   final double RAISEPERCENT2 = 1.05;

   
   System.out.println("Salaries BEFORE the raise");
   System.out.println(java.util.Arrays.toString(salary));
   
   for(int i=0; i < salary.length; i++)
   {
      if(salary[i] <= 70000)
         salary[i] = salary[i] * RAISEPERCENT;
      else 
         salary[i] = salary[i] * RAISEPERCENT2;
      System.out.println(salary[i]);
   }
   
   
    
    }//end of main
  }//end of pgm