import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class ReadDataFromFileEx1 {
   public static void main (String[] args) throws Exception  {
   
   //create a file object 
   File f2 = new File("sales1.txt"); 
   int amount = 0;
   int recCount = 0;
   int total = 0;
   double average = 0.0;
    
    //create a FILE scanner object
    Scanner in1 = new Scanner(f2);
    
    while(in1.hasNext()){ //hasNext meaning; does it have a next record, if true it keeps looping.
          //scan a line of data from the .txt file
          amount = in1.nextInt();
          recCount++;  
          total += amount;
          System.out.println(amount);
    }//end of while
    
    //close
    in1.close();
    
    System.out.println("Records Processed: " + recCount);
    System.out.println("Total Sales: " + total);
    System.out.println("Average Sale: " + (total/recCount));
    
    
  }//end of main
  
  }//end of pgm 