import javax.swing.JOptionPane;
import java.util.Scanner;

public class sMonthArray {

	public static void main(String[] args){ 
   
   int index = 0; 
   
   //create an array and ASSIGN values into the array
   String[] spanMonth = {"Enro", "Febreo", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};  
   
   //dump the contents of this array
   System.out.println(java.util.Arrays.toString(spanMonth));
   
   index = Integer.parseInt(JOptionPane.showInputDialog(null, "Select a month 1-12"));
   
   while(index < 1 || index > 12) { 
   index = Integer.parseInt(JOptionPane.showInputDialog(null, "pick the right number")); }
   
   JOptionPane.showMessageDialog(null, spanMonth[index - 1]);
   
   
   }///end of main
}//end of pgm

