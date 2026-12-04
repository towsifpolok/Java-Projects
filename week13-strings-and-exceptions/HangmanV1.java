import javax.swing.JOptionPane;

public class HangmanV1 {
   public static void main (String[] args) {
  
   JOptionPane.showMessageDialog(null, "Welcome to Hangstudent 120");
  
   String answer = "ocean";
   String userGuess = null;
   int tries = 0;
   final int MAXTRIES = 7;
   int index = 0;
   String [] userWord = new String[answer.length()];
   
   System.out.println(java.util.Arrays.toString(userWord));
   java.util.Arrays.fill(userWord, "_");
   System.out.println(java.util.Arrays.toString(userWord));
   userGuess = JOptionPane.showInputDialog(null, "Enter a letter");
   index = answer.indexOf(userGuess);
   System.out.println(index);
   userWord[index] = userGuess;
   System.out.println(java.util.Arrays.toString(userWord));
  
  }//end of main
  
 }//end of pgm