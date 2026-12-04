import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class randomArray {
	public static void main(String[] args){
    
    int index = 0;
    Random rand1 = new Random();
    
    
    
    String[] prize = {"$500", "iPad", "McDonald's Gift Card $200", "1 Bitcoin", "iPhone 15", "LOSE it ALL!"};
    index = rand1.nextInt(prize.length);  
    
    JOptionPane.showMessageDialog(null, "You won : " + prize[index]);
    
    }//end of main
  }//end of pgm