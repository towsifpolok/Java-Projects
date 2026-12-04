//Towsif Polok, Name of project: DreamCar.
//I- Input from clients about thier income, preferences, etc.
//P- Use of many logic
//O- A car of choice for my clients

import javax.swing.JOptionPane; 
import java.util.Scanner;
import java.util.Random;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
 
public class Phase1 {
	public static void main(String[] args){
    
    String name = null; 
    int car = 0;
    int income = 0;
    int warranty = 0;
    int answerYN = 0;
    int price = 0;
    int credScore = 0;
    int horsepower = 0;
    int intRate = 0;
    int hpPrice = 0;
    int numTimes = 0;
    int year1 = 0;
    int year2 = 0;
    int count = 0;
    int lowerNum = 10;
    int upperNum = 50;
    Random rand2 = new Random();
    int numberToGuess = rand2.nextInt(upperNum - lowerNum + 1) + lowerNum;
    
    final String appname = "DreamCar"; 
    
    System.out.println(appname);
 
    JOptionPane.showMessageDialog(null, "Welcome, we are excited to have you here!");
    JOptionPane.showMessageDialog(null, "We have 3 selection of cars from which you can purchase, but first we will ask you for some info.");
    
    name = JOptionPane.showInputDialog(null, "Enter your name");
    income = Integer.parseInt(JOptionPane.showInputDialog(null, "What's your annual income? Must be over $50,000"));
//req:2 (Error validation loop)
    while(income <= 50000) {
      income = Integer.parseInt(JOptionPane.showInputDialog(null, "ERROR! Minimum income required is OVER 50k to be qualified"));
    }
   
    car = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose your car \n 1 - Lamborghini Aventador, \n 2 - Porsche Panamera, \n 3 - Rolls Rooyce Phantom"));
    System.out.println(car);
    //(Error validation loop)
   while(car < 1 || car > 3) {
   car = Integer.parseInt(JOptionPane.showInputDialog(null, "ERROR! Must choose the option 1, 2 or 3. Choose your car: \n 1 - Lamborghini Aventador, \n 2 - Porsche Panamera, \n 3 - Rolls Rooyce Phantom"));
    
}
   
    switch(car) {
    case 1 :
       price = 150000;
        JOptionPane.showMessageDialog(null, "Lamborghini Aventador price : $" + price);
         break;
    case 2 :  
       price = 120000;
        JOptionPane.showMessageDialog(null, "Porsche Panamera price : $" + price); 
         break;
    case 3 :
      price = 200000;
       JOptionPane.showMessageDialog(null, "Rolls Royce price : $" + price);
         break;
             }
   
      credScore= Integer.parseInt(JOptionPane.showInputDialog(null, "We will determine your interest rate, what’s your credit score (Must be at least 550)"));
//req: 2 (Error validation loop)
     while(credScore < 550) {
     credScore = Integer.parseInt(JOptionPane.showInputDialog(null, "MUST be at least 550. Let's try that again"));
     }
     if(credScore >= 750)
      {intRate = 2;}
//req:1 (Use of compound statement &&)
   else if(credScore < 750 && credScore >= 650)
      {intRate = 5;}
   else if(credScore < 650 && credScore >= 550)
      {intRate = 10;}
  
      JOptionPane.showMessageDialog(null, "Your interest rate is " + intRate + "%");

      Scanner scan1 = new Scanner(System.in);
      
      System.out.println("Choose the corresponding # for your horsepower package \n 1 = 400 HP \n 2 = 500 HP \n 3 = 800 HP");
      horsepower = scan1.nextInt();
      
//req: 5 (invoke a method)
      hpPrice = Hpcalc(horsepower);
      JOptionPane.showMessageDialog(null, "The additional price for the horsepower package is $" + hpPrice);
      System.out.println("price = " + price);
      System.out.println("hpPrice = " + hpPrice);
      System.out.println(price + hpPrice);
      
      numTimes = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter the amount of copies of registration document that you desire"));
      
//req: 3 (Another loop)
      for(int i = 0; i < numTimes; i++)
      {
      System.out.println("****** REGISTRATION COPY ******");
      }//end of for
      Random rand1 = new Random();
      
      JOptionPane.showMessageDialog(null, "RAFFLE TIME!!! Let's find out how many years of free servicing you can get! (Years = Number of times it takes to match answers)");
      
//req: 3 (Another loop) 
     do
   {
      year1 = rand1.nextInt(6) +1;
      year2 = rand1.nextInt(6) +1;
//req: 4 (use of abbriviated incrementor)
      count++;
      JOptionPane.showMessageDialog(null, "Does it match? " + year1 + " " + year2);                                                   
   }while(year1 != year2);
      JOptionPane.showMessageDialog(null, "You get " + count + " years of servicing without charge!");
  
//req: 8 (Something I learned new) guess the number!    
    Scanner scanner = new Scanner(System.in);
    
    JOptionPane.showMessageDialog(null, "Before we depart, you can guess the amount of car wash pass that has been randomly chosen for you between 10 - 50. (Let's do it, just for fun!)");
        System.out.println("Your pass is between " + lowerNum + " and " + upperNum + ".");

        while (true) {
            System.out.print("Enter your guess: ");
            int userGuess = scanner.nextInt();
            

            if (userGuess < lowerNum || userGuess > upperNum) {
                System.out.println("Please guess within the valid range.");
            } else if (userGuess < numberToGuess) {
                System.out.println("Try a higher number.");
            } else if (userGuess > numberToGuess) {
                System.out.println("Try a lower number.");
            } else {
                System.out.println("You got it right! Our offer is " + numberToGuess + " free car wash passes, hope your glad!");
                break;
            }
        }

               scanner.close();        
  
    	}//end of main
      //method starts here
      public static int Hpcalc(int horsepower1)
      {
       int hpPrice1 = 0;
      
       switch(horsepower1)
      {
         case 1 : 
            hpPrice1 = 1000;
            break;
         case 2 : 
            hpPrice1 = 1500;
            break;
         case 3 : 
            hpPrice1 = 3000;
            break;
      }//end of switch   
         return hpPrice1; 
         
       }//end of method 
    }//end of the pgm 