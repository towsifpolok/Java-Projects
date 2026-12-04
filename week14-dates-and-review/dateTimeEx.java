import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class dateTimeEx {
    public static void main(String[] args) {
    
    //create a current date object
    LocalDate curDate = LocalDate.now();
    LocalDate dueDate = LocalDate.of(2023, 11, 25);
    
    System.out.println(curDate);
    System.out.println(dueDate);
    
    //create a current time object 
    LocalTime curTime = LocalTime.now();   
    
    System.out.println(curTime);   
    
    System.out.println("Your project phase 3 is due on : " + dueDate);
    
    long days = ChronoUnit.DAYS.between(curDate, dueDate);
    System.out.println(days);
    
    if(curDate.isAfter(dueDate))
    {
      System.out.println("Your project is OVERDUE");
    }
    else if (curDate.equals(dueDate))
    {
      System.out.println("Your project is due today");
    }
    else
    {
      System.out.println("Your project is due in " + days + " days");
    }
    
  }//end of main
  
  }//end of pgm 