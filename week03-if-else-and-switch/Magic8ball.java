import java.util.Scanner;
import java.util.Random;
import javax.swing.JOptionPane;


   public class Magic8ball {

	   public static void main(String[] args){
   
   JOptionPane.showMessageDialog(null, "Welcome to the Magic 8-Ball, where your quesions will be answered!");
   

      String string1 = null;
       int num = 0; 
      
      
      Scanner scan1 = new Scanner(System.in);
      Random rand1 = new Random();
      System.out.println("Ask a yes or no question");
      
      string1 = scan1.nextLine(); 
      num = rand1.nextInt(8)+1;
      
      
      switch (num)
      {
      case 1 :
         System.out.println("Absolutely");
         break;
       case 2 :
         System.out.println("Correct!");
         break;
       case 3 :
         System.out.println("I don't think so");         
         break;
       case 4 :
         System.out.println("Why would you say that?!");     
         break;
       case 5 :
         System.out.println("That is very true");   
         break;
       case 6 :
         System.out.println("Never!");
         break;
        case 7 :
         System.out.println("I believe in you");
         break;
       default : 
         System.out.println("Yes");
      
      }//end of switch 
    

      
	
	}//end of main
}//end of pgm 