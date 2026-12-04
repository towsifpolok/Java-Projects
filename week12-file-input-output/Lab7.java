import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class Lab7 {
   public static void main (String[] args) throws Exception  {
   
   
   File f1 = new File("dailyAttendance.txt"); 
   int amount = 0;
   int recCount = 0;
   int total = 0;
   double average = 0.0;
    
    Scanner in1 = new Scanner(f1);
    
    while(in1.hasNext()){ 
          amount = in1.nextInt();
         
          recCount++;  
          total += amount;
          System.out.println(amount);
    }//end of while
    
    //close
    in1.close(); 
    
    System.out.println("Records Processed: " + recCount);
    System.out.println("Total attendance: " + total);
    System.out.println("Average attendance: " + (total/recCount));
    
  
    
  }//end of main
  
  }//end of pgm 