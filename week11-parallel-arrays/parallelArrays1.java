//This will help with the project phase #3(parallel Arrays)
              
import javax.swing.JOptionPane;

public class parallelArrays1 {

   public static void main (String[] args) {
   
   String [] vCode = {"a01", "a02", "b01", "b02", "c03"};
   String [] product = {"Snickers", "M&Ms", "Granola Bar", "Doritos", "Classic Lays"};
   String result = null;
   
   //invoke the method
   result = find1(vCode, product);
   
   System.out.println(result);
      
   }//end of main
   
      public static String find1(String [] code, String [] prod)
  {
         int index = 0;
         String userIn = null;
         
         for(int i=0; i < code.length; i++)
         {
            System.out.println(code[i] + " : " + prod[i]);
         }
         
         userIn = JOptionPane.showInputDialog(null, "Select a code");
         
         java.util.Arrays.sort(code);//its already sorted, don't really need it
         index = java.util.Arrays.binarySearch(code, userIn);
         
         if(index < 0)
            return "INVALID CODE. Please pick the code within the list";
         else
            return  prod[index];
      
  }//end of method
    }//end of pgm 