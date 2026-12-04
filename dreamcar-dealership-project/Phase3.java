//Phase 3
import java.text.DecimalFormat;
import javax.swing.JOptionPane;
import java.io.File;
import java.util.Scanner;
import java.time.LocalDate; 
import java.time.temporal.ChronoUnit;
import java.util.Random;
public class Phase3 {

   public static void main (String[] args)  throws Exception {
   
   String intro = "       Hello! Welcome to your DreamCar dealership!       ";
//Req: p3-4 (String method)
   System.out.println(intro);
   System.out.println(intro.trim());
//Req: P3-1 (Parallel arrays) 
   String [] carArr = new String [3];
   int [] priceArr = new int [3];
   //creating file objects 
   File f1 = new File("file1.txt"); 
   File f2 = new File("file2.txt");
   
   String name = null;
   String intPrice = null;
   int userChoice = 0;
   double price = 0.0;
   int car = 0;
   int income = 0;
   int warranty = 0;
   int answerYN = 0;
   int credScore = 0;
   int horsepower = 0;
   double intRate = 0.0;
   int hpPrice = 0;
   int numTimes = 0;
   int index = 0;
   int feature = 0;
   int lowerNum = 10;
   int upperNum = 50;
   Random rand2 = new Random();
   int numberToGuess = rand2.nextInt(upperNum - lowerNum + 1) + lowerNum;
   
   
   JOptionPane.showMessageDialog(null, "Welcome, we are excited to have you here!");
   JOptionPane.showMessageDialog(null, "We have 3 selection of cars from which you can purchase.");
   
    name = JOptionPane.showInputDialog(null, "Enter your name");
//Req:p3-2 (loading the arrays with data from text files)    
   Scanner in1 = new Scanner(f1);
   for(int i = 0; i < carArr.length; i++){
          carArr[i] = in1.nextLine();  
   }
   
   Scanner in2 = new Scanner(f2);
   for(int i = 0; i < priceArr.length; i++){
          priceArr[i] = in2.nextInt();  
       System.out.println((i + 1) + " : " + carArr[i] + "  -  " + priceArr[i]);
         }
         
    userChoice = Integer.parseInt(JOptionPane.showInputDialog(null, "Choose which car you'd like: 1,2 or 3"));
    //validation loop
    while(userChoice > 3 || userChoice == 0) {
    userChoice = Integer.parseInt(JOptionPane.showInputDialog(null, "INVALID input - Please choose the number corresponding with your desired vehicle. (1 or 2 or 3)"));
         }
         
    JOptionPane.showMessageDialog(null, "Excellent choice! You chose: " + carArr[userChoice - 1] + " for " + priceArr[userChoice - 1]);
    //gotta put an if statement 
       if(userChoice == 1) 
         JOptionPane.showMessageDialog(null, carArr[userChoice - 1] + " is equipped with a V12 and 600 horsepower!");
       else if(userChoice == 2)
         JOptionPane.showMessageDialog(null, carArr[userChoice - 1] + " is equipped with a W16 and a whopping 1,000 horsepower!");
       else
         JOptionPane.showMessageDialog(null, carArr[userChoice - 1] + " features corner air suspension and built in mini fridge for your ultimate luxury!");
         
         
         //additional feature for the car
//Req: p3.6 (The use of confirm box for yes/no questions)         
         feature = JOptionPane.showConfirmDialog(null, "As a first time guest, We woould like offer get additional features for your vehicle. Do you accept our offer?");
         
   if(feature == 0 && userChoice == 1)
      JOptionPane.showMessageDialog(null, "EXCELLENT! The " + carArr[userChoice - 1] + " offers full carbon fiber interior.");
   else if(feature == 0 && userChoice == 2)
        JOptionPane.showMessageDialog(null, "EXCELLENT! The " + carArr[userChoice - 1] + " offers extra 200 horsepower for your engine."); 
   else if(feature == 0 && userChoice == 3)
        JOptionPane.showMessageDialog(null, "EXCELLENT! The " + carArr[userChoice - 1] + " offers custom made art which you can install in your dashboard.");
        
        
         //Income talk
      JOptionPane.showMessageDialog(null, "We will get started with your annual income, it must be at least 75k.");
      income = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter your annual income after tax"));
         
//req: p3-5 (Error validation loop)
    while(income < 75000) {
      income = Integer.parseInt(JOptionPane.showInputDialog(null, "ERROR! Minimum income required to be at least 75k to be qualified"));
    }

     credScore= Integer.parseInt(JOptionPane.showInputDialog(null, "We will determine your interest rate, what’s your credit score? (Must be at least 550)"));
//req: p3-5 (Error validation loop)
   while(credScore < 550) {
     credScore = Integer.parseInt(JOptionPane.showInputDialog(null, "MUST be at least 550. Let's try that again"));
     }
   if(credScore >= 750)
      {intRate = 2;}
   else if(credScore < 750 && credScore >= 650)
      {intRate = 5;}
   else if(credScore < 650 && credScore >= 550)
      {intRate = 10;}
      JOptionPane.showMessageDialog(null, "Your interest rate is " + intRate + "%");
      
      
//Req: p3-9 (Usefulness, it's letting the user know how much monthly interest payment they have to make) 
      JOptionPane.showMessageDialog(null, "Your monthly interest payment is: " + priceArr[userChoice - 1] * (intRate/100)/12);
      //sales tax
      JOptionPane.showMessageDialog(null, "According to the law in Virginia, the state tax is 4.15%");
      JOptionPane.showMessageDialog(null, "Sales tax: 4.15%, which adds up to $" + priceArr[userChoice - 1] * .0415);
      
   double totalPrice = priceArr[userChoice - 1] + priceArr[userChoice - 1] * 0.0415 + priceArr[userChoice - 1] * (intRate / 100) / 12;
   
//Req: p3-8 (Another feature that I've learned. This allows me to use comma for the final price and reduced to 2 decimal point.)
      DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        String formattedTotalPrice = decimalFormat.format(totalPrice);
      JOptionPane.showMessageDialog(null, "Thank you for your purchase. You purchased " + carArr[userChoice - 1] + " for the total price of " + formattedTotalPrice);

      
      
      LocalDate curDate = LocalDate.now();
      LocalDate dueDate = LocalDate.of(2024, 04, 01);

//Req: p3-7 (use of system date: arrival time)
    long days = ChronoUnit.DAYS.between(curDate, dueDate);         
    JOptionPane.showMessageDialog(null, "Your vehicle is expected to be delivered on : " + dueDate + ", which indicates it will take " + days + " days to arrive");
    
        JOptionPane.showMessageDialog(null, "Before we depart, you can guess the amount of car wash pass that has been randomly chosen for you between 10 - 50. (Let's do it, just for fun!)");
        System.out.println("Your pass is between " + lowerNum + " and " + upperNum + ".");

    Scanner scanner = new Scanner(System.in);
            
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
 }//end of pgm   