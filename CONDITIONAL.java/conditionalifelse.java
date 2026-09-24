//package CONDITIONAL.java;
import java.util.*;
public class conditionalifelse 
{
    public static void main(String[] args)
    {
     
      //int age = 10;
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your age");
      int age = sc.nextInt();
      if(age == 18)
      {
        System.out.println("Eligible");
      }
      else if(age < 18 && age > 0)
      {
        System.out.println("Not Eligible");
      }
      else
      {
        System.out.println("Invalid");
      }
     


      //Nested
     /* 
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your age");
      int age = sc.nextInt();

      System.out.println("Indiancitizenship:True/False");
      boolean citizen = sc.nextBoolean();

      if(age >= 18)
      {
        if (citizen)
        {
          System.out.println("Eligible");
        }
        else
          {
          System.out.println(" Not Eligible");
        }
      }
      else
      {
        System.out.println("Age less than 18");
      }
     */

      //Switch
     /* 
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Day Number(1-7)");
      int day = sc.nextInt();

      switch(day)
      {
        case 1:
          System.out.println("Monday");
          break;

        case 2:
          System.out.println("Tuesday");
          break;

        case 3:
          System.out.println("wednesday");
          break;

        case 4:
          System.out.println("Thursday");
          break;

        case 5:
          System.out.println("Friday");
          break;

        case 6:
          System.out.println("Saturday");
          break;

        case 7:
          System.out.println("Sunday");
          break;

        default:
          System.out.println("Invalid");

      }
     */

    //Voting code using switch
    /* 
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your age");
    int age = sc.nextInt();

    String result = (age >= 18)? "yes" : "no"; // turnary operator

    switch(result)
    {
        case "yes":
          System.out.println("eligible");
          break;

        case"no":
          System.out.println("Not eligible");
          break;

        default:
          System.out.println("wednesday");
          
    }
          */
     
    
/* 
    System.out.println("Combine condition using logical operators");
    int age =25;
    boolean citizen = true;
    if(age>=18 && citizen)
    {
        System.out.println("eligible");
    }
        else 
        {
            System.out.println("not eligible");
        }
*/

    }

    }

    
