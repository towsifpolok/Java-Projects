//practice the switch/case structure 
//translate 

import java.util.Scanner;


public class SwitchEx1 {

	public static void main(String[] args){

		System.out.println("ITP120 - Java Programming");
	
      int num = 0; 
      
      Scanner scan1 = new Scanner(System.in);
      
      System.out.println("Enter a number 1-5");
      num = scan1.nextInt();
      
      switch (num)
      {
      case 1 :
         System.out.println("EINS");
         break;
       case 2 :
         System.out.println("ZWEI");
         break;
       case 3 :
         System.out.println("DREI");         
         break;
       case 4 :
         System.out.println("VIER");     
         break;
       case 5 :
         System.out.println("FUNF");   
         break;
       default : 
         System.out.println("I don't know that number");
      }
     
           
	}//end of main
}//end of the pgm