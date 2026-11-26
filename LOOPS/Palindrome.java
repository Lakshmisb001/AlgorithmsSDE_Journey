package LOOPS;

import java.util.Scanner;

public class Palindrome 
{
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the number");
      int num = sc.nextInt();
      int temp = num;
      int result = 0;
      while(num > 0)
    {
        int digit = num % 10;
        num = num / 10;
        result = result * 10 + digit;

    }
      if(temp == result)
      {
        System.out.println("palindrome");
      }
      else
     {
        System.out.println("Not palindrome");
      }

      sc.close();
    }
}
