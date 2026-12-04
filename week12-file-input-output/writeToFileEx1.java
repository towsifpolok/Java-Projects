import javax.swing.JOptionPane;
import java.io.File;
import java.io.PrintWriter;

public class writeToFileEx1 {
   public static void main (String[] args) throws Exception  {
   
   //create a file object 
   File f1 = new File("grocery.txt"); 
   String item = null;
   int recCount = 0;
   int answerYN = 1; 
   
   
   if(f1.exists())
      {
      System.out.println("File Already Exists");
      System.exit(0);
      }
      
    //create a printWriter object
    PrintWriter out1 = new PrintWriter(f1);
    
    do{
    
          item = JOptionPane.showInputDialog(null, "Enter an item to add to your grocery list : ");
         
          answerYN = JOptionPane.showConfirmDialog(null, "Would you like to add anohter item to your list?");
          
      if(answerYN == 1)
          //this writes a record of data to the .txt file
          out1.print(item); 
      else 
          //this writes a record of data to the .txt file
          out1.println(item);
          
    }while(answerYN == 0);
       
    //don;t forget to close the file
    out1.close();
    
    
      
  }//end of main
  
  }//end of pgm 