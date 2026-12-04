
public class StringMethodV1 {
   public static void main (String[] args) {
      
   String myStr = "8333 Little River Turnpike ";
   String myStr2 = "Virginia";
   char myChar = ' ';
   String resultStr = null;
   boolean myBool = false;
   int resultInt = 0;
   
   //charAt()
   //myChar = myStr.charAt(5);
   System.out.println(myChar);   
   
   //concat()
   resultStr = myStr.concat(myStr2);
   System.out.println(resultStr);
   
   //contains()
   myBool = myStr.contains("VA");
   System.out.println(myBool);
   
   //endsWith()
   myBool = myStr.endsWith("Turnpike ");
   System.out.println(myBool);
   //startsWith
   
   //indexOf()
   resultInt = myStr.indexOf("8");
   System.out.println(resultInt);   
  }//end of main
  
  }//end of pgm 