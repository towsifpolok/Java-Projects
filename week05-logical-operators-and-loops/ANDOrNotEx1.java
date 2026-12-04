//Compound condition - And, Or, Not 
//

import javax.swing.JOptionPane;
import java.util.Random;

public class ANDOrNotEx1 {

	public static void main(String[] args){


     double gpa = 3.3;
     int credits = 15;
     String major = "BIO";
     boolean dList = false;
     boolean visa = false; 
     boolean mc = false;
     boolean amex = false; 
     int mfa = 0;
     int userIn = 0; 
     int expYear = 2024;
     
     Random rand1 = new Random();
     
	//the use of AND && 
   if((gpa >= 3.2) && (credits >= 15) && (major != null))
          {dList = true;}
       else
          {dList = false;}
          
    JOptionPane.showMessageDialog(null, "Dean's list : " + dList); 
    
    //just write the variable because it knows whether it's true or not 
    if((visa) || (mc) || (amex)) 
      {JOptionPane.showMessageDialog(null, "Valid Credit Card Selected");}
    else
      {JOptionPane.showMessageDialog(null, "Invalid - Must Choose a Credit Card");} 
      
    mfa = rand1.nextInt(900) +100; 
    userIn = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter this MFA code : " + mfa));
	
   if(userIn != mfa)
      {JOptionPane.showMessageDialog(null, "Invalid MFA code");}
      else
         {JOptionPane.showMessageDialog(null, "Login VERIFIED");}
         
   //combine AND and NOT 
   
   if(((visa) || (mc) || (amex)) && (expYear >= 2023))
      {JOptionPane.showMessageDialog(null, "Valid Credit Card Selected");}
    else
      {JOptionPane.showMessageDialog(null, "Invalid");} 
      
	}//end of main()
}//end of pgm 