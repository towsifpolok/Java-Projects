import javax.swing.JOptionPane;
import java.util.Scanner;

public class Billing {

	public static void main(String[] args){ 
   
   double charge = 0.0;
   double lb = 0.0; 
   int size = 0; 
   
   lb = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter the package weight in pounds"));
   size = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the box size 1 - 5"));
   size = validSize(size);
      
   //invoke this method 
   charge = calcShipping(lb, size);
   
   JOptionPane.showMessageDialog(null, "Shipping charge for this package is : $" + charge);  
      
    }//end of main
    //Method 
    public static double calcShipping(double lb1, int size1)
   { 
      double charge1 = 0.0;
      
      charge1 = (lb1 * 2) + 3;
      
      if(lb1 < .2)
         charge1 = 0;
         
      switch(size1)
      {
         case 1 : 
            charge1 += .50;
            break;
         case 2 : 
            charge1 += .75;
            break;
         case 3 : 
            charge1 += 1.25;
            break;
         case 4 : 
            charge1 += 1.75;
            break;
         case 5 : 
            charge1 += 2.25;
            break;
      }//end of switch  
      
      return charge1;
    }//end of method
    
   public static int validSize(int size1)
   {
      while(size1 < 1 || size1 > 5)
      {
         size1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Error - Enter the box size 1 - 5"));
      }
      return size1;
      
      }//end of method
      
}//end of pgm