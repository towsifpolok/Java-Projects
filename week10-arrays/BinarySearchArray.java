import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class BinarySearchArray {
	public static void main(String[] args){
   String userIn = null;
    int index = 0;
   String[] vCode = {"A1", "A2", "A3", "B1", "B2", "C2"}; 
   
   //Search the array using .binarySearch()
   //this will return the index # of where it found the match
   //OR if there is no match then it returns a negative
   //Must sort the array before using binarySearch()
   java.util.Arrays.sort(vCode);
   
   userIn = JOptionPane.showInputDialog(null, "Enter a vending code");
   index = java.util.Arrays.binarySearch(vCode, userIn);
   
   System.out.println(index);
   
   
       
    
    }//end of main
  }//end of pgm