import java.util.Random;
import java.util.Scanner;

public class Games1 {

	public static void main(String[] args){ 
   
      System.out.println("Welcome to your games 120");
      
      Scanner scan1 = new Scanner(System.in);
      
      int card = 0; 
      int numTimes = 0;
      
      System.out.println("How many cards do you want");
      numTimes = scan1.nextInt();
      
      for(int i =0; i < numTimes; i++)
      {
      //invoke the method
      
      card = dealCard();
      System.out.println("You were dealt a : " + card);
      }// of for 
   
      
      
    }//end of main
    //you can write your methods here
    public static int dealCard()
    {
    
     Random rand1 = new Random();
     int card1 = 0;
     
     card1 = rand1.nextInt(13) +2;
     
     return card1;
    
    }//end of method
    
}//end of pgm