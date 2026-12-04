import java.io.File;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.PrintWriter;
import java.time.LocalDate; 

public class ExamReview {
    public static void main(String[] args) throws Exception {
    
    String fileName = null; 
    String fileName2 = "interest";
    double ccArr[] = new double[5];
    double interest = 0.0;
    int count = 0;
    double total = 0.0;
    
    fileName = JOptionPane.showInputDialog(null, "Enter the full .txt file name");
    File f1 = new File(fileName);
    fileName2 = createDateFileName(fileName2);
    File f2 = new File(fileName2);
    
    Scanner in1 = new Scanner(f1);
    
    PrintWriter out1 = new PrintWriter(f2);
    
    for(int i = 0; i < ccArr.length; i++)
    {
         ccArr[i] = in1.nextDouble();
         System.out.println(ccArr[i]);
         interest = (ccArr[i] * 0.08)/12;
         //System.out.println(interest);
         out1.println(interest); 
         count++;
         total += ccArr[i];
    }
    System.out.println("Record Count : " + count);
    System.out.println("Total Charges : $" + total);
    
    out1.close();
    in1.close();   
    
    }
    //invoke method
    public static String createDateFileName(String fName)
    {
         LocalDate curDate = LocalDate.now();
         //System.out.println(curDate);
         fName = fName + curDate + ".txt";
    
    return fName; 
    }
  }