//create a method to output the contents of ANY .txt file 
import java.util.Scanner; 
import java.io.File;
import javax.swing.JOptionPane;


public class FileMethod1 {
   public static void main (String[] args) throws Exception  {
   
   int recCount = 0; 
   String fileName = null;
   
   fileName = JOptionPane.showInputDialog(null, "Enter the full .txt file name");
   
   recCount = outputFile(fileName);
   
   
  }//end of main    
  
  
   public static int outputFile(String fileName) throws Exception {
   
   String record = null;
   int recCount1 = 0; 
   
   File f1 = new File(fileName);//create the file object first 
   Scanner in1 = new Scanner(f1);//then scan the file object using scanner
   
   while(in1.hasNext()){
      record = in1.nextLine();
      System.out.println(record);
      recCount1 += 1; 
   }//end of loop
   
   in1.close();
   System.out.println("Records processed: " + recCount1); 
   
   return recCount1;
   
    }//end of method
  
  }//end of pgm  