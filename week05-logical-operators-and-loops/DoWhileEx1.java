//practice do while loop - PREtest
//Roll a pair of dice until a pair is rolled

import javax.swing.JOptionPane;
import java.util.Random;

public class DoWhileEx1 {

	public static void main(String[] args){
   
   int dice1 = 1;
   int dice2 = 1;
   int count = 0;
   
   Random rand1 = new Random();
   
   
   
    do
    {
       dice1 = rand1.nextInt(6) +1;
       dice2 = rand1.nextInt(6) +1;
      //count = count + 1;
       count++; 
    
    JOptionPane.showMessageDialog(null, "you rolled : " + dice1 + " " + dice2);
    }
   while(dice1 != dice2);
   
   JOptionPane.showMessageDialog(null, "Number of rolls to get a pair : " + count);
   
   
	}//end of main()
}//end of pgm 