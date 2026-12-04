// I want the user to have the choice whether they want to redo the prize
import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class tryArray {
	public static void main(String[] args){
    
    int index = 0;
    int answerYN = 0;  
    Random rand1 = new Random();
    
    do {
    String[] prize = {"$500", "iPad", "McDonald's Gift Card $200", "Bitcoin", "iPhone 15", "LOSE it ALL!"};
    index = rand1.nextInt(prize.length);
    
    JOptionPane.showMessageDialog(null, "You won : " + prize[index]);
    answerYN = JOptionPane.showConfirmDialog(null, "Do you want another prize?");
    System.out.println(answerYN);
    }
    while( answerYN == 0);
    
    
    
    
  }//end of main
  }//end of pgm