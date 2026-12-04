import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Update1 {

   public static void main (String[] args)   throws Exception {
   
   String fileName = null;
   String fileName2 = "top100New.txt";
   String record = null;
  
   fileName = JOptionPane.showInputDialog(null, "Enter the full .txt file name you want to update");
   
   //create the file object
   File f1 = new File(fileName);
   File f2 = new File(fileName2);
   
   //input Scanner
   Scanner in1 = new Scanner(f1);
   
   //create a PrintWriter object
   PrintWriter out1 = new PrintWriter(f2); 
   
   //Need a loop here    //Food & Drug Stores
   while(in1.hasNext()){
   record = in1.nextLine();
   record = record.replace("Food & Drug Stores", "Pharmacy");  
   out1.println(record); 
   }
   //Need to use a String method in this loop 
   //See the notes on the board 
   
   
   
   in1.close();
   out1.close();
   
      
  }//end of main()
  
 }//end of pgm