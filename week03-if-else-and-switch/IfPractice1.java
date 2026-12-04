//practice using if/else and if/else if/else
//random numbers
//JOptionPane - confirm box and input box

import java.util.Scanner;
import java.util.Random;

public class IfPractice1 {

	public static void main(String[] args){

		System.out.println("ITP120 - Java Programming");
	
      int sales = 0;
      int salesGoal = 5000;
      int bonus = 0;
      
      Scanner scan1 = new Scanner(System.in);
      Random rand1 = new Random();
      
      System.out.println("Enter your sales for this week");
      sales = scan1.nextInt();
      
      if(sales >= salesGoal)
         {
            bonus = 500;
         }
      else
         {
            bonus = 0;
         }
      
      System.out.println("Your weekly bonus is : $" + bonus);
      
      if(sales >= 5000)
      {bonus = 500;}
      else if(sales >= 3000)
      {bonus = 300;}
      else if(sales >= 1000)
      {bonus = 100;}   
      else
         {bonus = 0;}
     System.out.println("Your weekly bonus is : $" + bonus); 
     
     //random number generation
     int dice = 0;
     
     
     //6 possibilities 
     //starting with 1
     dice = rand1.nextInt(6) +1 ;
     System.out.println("You rolled : " + dice);
     
	}//end of main
}//end of the pgm