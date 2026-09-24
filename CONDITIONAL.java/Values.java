//package CONDITIONAL.java;

public class Values 
{
    public static void main(String[] args)
    {
        /* 
      int num1 = 10;
      int num2 = 10;

     if(num1 == num2)  // == works for primitive data type 
     //if(num1.equals(num2))    // this is object Invoking
      {
        System.out.println("True");
      }
      else
      {
       System.out.println("False");
      }

      */


      //int day = "Saturaday";

      String day = "Saturday";
      //if(day == "Saturday")  // incompatiable opreands string and int
      if(day.equals(day))
      {
        System.out.println("Holiday");
      }
      else
      {
        System.out.println("working day");
      }

    }
    
}
