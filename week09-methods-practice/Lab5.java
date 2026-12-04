import javax.swing.JOptionPane;
import java.util.Scanner;

public class Lab5 {

	public static void main(String[] args){ 
   
   int game = 0;
   int bet = 0;
   int amount = 0;
   
   game = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter which number of game you want to play \n 1 - Black Jack \n 2 - Roulette \n 3 - Poker"));
   while(game < 1 || game > 3)   {
   game = Integer.parseInt(JOptionPane.showInputDialog(null, "Please pick between 1 and 3"));
   }
   bet = Integer.parseInt(JOptionPane.showInputDialog(null, "How much do you want to bet. Poker must be from 50 - 500 and everything else is from 10 - 100"));
  
   //invoke this method 
   amount = validbet(game, bet);
  
    System.out.println("Thank you for your bet of $ " + bet + " for the game of " + game); 
       }//end of main 
    //Method 
      public static int validbet(int game1, int bet1) {
         
       int amount1 = 0;
            if (game1 == 3) 
           while(bet1 < 50 || bet1 > 500)
           {
            bet1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Please pick between 50 - 500 bet"));
            }
            else
            while(bet1 < 10 || bet1 > 100)
            {
            bet1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Please pick between 10 - 100 bet"));
            }
    return bet1;
            }
}//end of pgm