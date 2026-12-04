//practice nested if statements 
//usee INPUT dialog boxes 
//I - age, level
//P - nested if 
//O - The team they are assigned to 



import java.util.Scanner;
import javax.swing.JOptionPane;

public class NestedIfEx1 {

	public static void main(String[] args){
   
   int age = 0;
   int level = 0;
   String name = null;
   String team = null;
   
   JOptionPane.showMessageDialog(null, "Welcome to Team120");
   
   //input dialog box
   name = JOptionPane.showInputDialog(null, "Enter your full name");
   System.out.println(name);
   
   age = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter your age"));
   //the input dialog ALWAYS treats the input as a STRING 
   //Covert the String data to INT
   level = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter level 1 or 2"));
   
   /*
   if(condition)
      if(condition)
       //true logic
      else 
        //false logic
   else 
         if(condition)
         //true logic 
       else
       //false logic 
    */
    
   if(age >= 18)
      if(level == 1)
       {team = "ROOKIES";}
      else 
        {team = "energizers";} 
   else 
         if(level == 1)
         {team = "EGGS";}
       else
         {team = "PRODIGIES";}
         
    JOptionPane.showMessageDialog(null, "You are assigned to team:  " + team);
         
     
   
    
	}//end of main
}//end of the pgm