import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class HighValArrayV2 {
	public static void main(String[] args){
    
   int[] sale = {23500, 34200, 27300, 43100, 29400}; //this would work with any amount with any numbers/ making it flexible
   
   System.out.println("Array BEFORE sort");
   System.out.println(java.util.Arrays.toString(sale));
   
   
   //sort an array
   java.util.Arrays.sort(sale);
   
   System.out.println("Array AFTER sort");
   System.out.println(java.util.Arrays.toString(sale));
  
    
   System.out.println("---------------------------");
   System.out.println("LOWEST Value");
   System.out.println(sale[0]);
   System.out.println("HIGHEST Value");
   System.out.println(sale[sale.length - 1]);
   
  


    
    
    }//end of main
  }//end of pgm