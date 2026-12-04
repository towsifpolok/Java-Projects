//practice do while loop - POST test
//Trivia questions 

import javax.swing.JOptionPane;
import java.util.Random;

public class DoWhileEx2 {

	public static void main(String[] args){
   
   int userAnswer = 0;
   int count = 0; 
   
   do
   {
      userAnswer = Integer.parseInt(JOptionPane.showInputDialog(null, "How many students attend NVCC? \n" + 
                                                         "1 - 24600 \n" + 
                                                         "2 - 32800 \n" +
                                                         "3 - 53500 \n" ));
      count = count + 1;
                                                         
   }while(userAnswer != 3);
   
   System.out.println("Great you got it right. It took you " + count + " Tries");
   
   
   
   
    
	}//end of main()
}//end of pgm 