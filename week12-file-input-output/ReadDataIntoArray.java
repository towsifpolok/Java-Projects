import java.util.Scanner; 
import java.io.File;

public class ReadDataIntoArray {
   public static void main (String[] args) throws Exception  {
   
   //create a file object 
   File f2 = new File("sales1.txt"); 
   int recCount = 0;
   int total = 0;
   double average = 0.0;
   int [] salesArr = new int [6];
   int index = 0; 
   
    //create a FILE scanner object
    Scanner in1 = new Scanner(f2);
    
    while(in1.hasNext()){ //hasNext meaning; does it have a next record, if true it keeps looping 
          //scan a line of data from the .txt file
          salesArr[index] = in1.nextInt(); //index is 0; then it scans the file then put it in the array
          recCount++; 
          
          total += salesArr[index]; //total = total + amount
          System.out.println(salesArr[index]); 
          index++;
    }//end of while  
    
    //close
    in1.close();
    
    System.out.println("Records Processed: " + recCount);
    System.out.println("Total Sales: " + total);
    System.out.println("Average Sale: " + (total/recCount));
    
    System.out.println(java.util.Arrays.toString(salesArr)); 
    
  }//end of main
  
  }//end of pgm  