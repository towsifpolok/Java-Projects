import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class TryCatchEx1 {

   public static void main (String[] args)   throws Exception {
   
   String intro = "       Hello!, Welcome to DreamCar dealership!       ";
   System.out.println(intro);
   System.out.println(intro.trim());
   String fileName = null;
   String fileName2 = "top100New.txt";
   int [] testArr = {5, 10, 20};
   fileName = JOptionPane.showInputDialog(null, "Enter the full .txt file name you want to update");
   
   //create the file object
   File f1 = new File(fileName);
   File f2 = new File(fileName2);
   
   //input Scanner
   Scanner in1 = new Scanner(f1);
   
   //create a PrintWriter object
   PrintWriter out1 = new PrintWriter(f2); 
   
   //Need a loop here
   //Need to use a String method in this loop 
   //See the notes on the board 
   
   
   
   in1.close();
   out1.close();
   
   //learn the try/catch logic. The purpose is to catch run-time errors so your program does not blow up.
   try {
   System.out.println(testArr[2]);
   }
   catch (Exception e)
   {
      System.out.println("Index is out of bounce.   Try again.");
   }
   
  }//end of main()
  
 }//end of pgmtxtx