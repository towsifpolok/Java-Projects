//practice do while loop - POST test
//Trivia questions 
//confirm 0 - yes, 1 - no, 2 - cancel, -1 - X

import javax.swing.JOptionPane;
import java.util.Random;

public class DoWhileEx3 {

	public static void main(String[] args){
   
   int userAnswer = 0;
   int count = 0;
   int answerYN = 1;
   
    do
   {
      userAnswer = Integer.parseInt(JOptionPane.showInputDialog(null, "How many students attend NVCC? \n" + 
                                                         "1 - 24600 \n" + 
                                                         "2 - 32800 \n" +
                                                         "3 - 53500 \n" ));
      count = count + 1;
      
      if(userAnswer != 3) 
         answerYN = JOptionPane.showConfirmDialog(null, "Do you want to try again?");
      else
         answerYN = 1;
         
                                                         
   }while(answerYN == 0);
   
   System.out.println("Great you got it right. It took you " + count + " Tries");
   

   
    
	}//end of main()
}//end of pgm 