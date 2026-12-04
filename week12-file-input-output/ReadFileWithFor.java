//create an array with 6 cells
//read the .txt file which has 10 records

import java.util.Scanner; 
import java.io.File;

public class ReadFileWithFor {
   public static void main (String[] args) throws Exception  {
   
   //create a file object 
   File f2 = new File("sales2.txt"); 
   int recCount = 0;
   int total = 0;
   double average = 0.0;
   int [] salesArr = new int [10];
  
   
    //create a FILE scanner object
    Scanner in1 = new Scanner(f2);
    
    for(int i = 0; i < salesArr.length; i++){
          //scan a line of data from the .txt file
          salesArr[i] = in1.nextInt(); //index is 0; then it scans the file then put it in the array
          recCount++; 
          
          total += salesArr[i]; //total = total + amount
          System.out.println(salesArr[i]); 
    }//end of while  
    
    //close 
    in1.close();
    
    System.out.println("Records Processed: " + recCount);
    System.out.println("Total Sales: " + total);
    System.out.println("Average Sale: " + (total/recCount));
    
    System.out.println(java.util.Arrays.toString(salesArr)); 
    
  }//end of main
  
  }//end of pgm  