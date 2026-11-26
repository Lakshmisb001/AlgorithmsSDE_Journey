package LOOPS;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the number");
      int num = sc.nextInt();
      int count = 0;
      int digit;
      while(num > 0)
      {
        digit = num % 10;
        num = num / 10;
        count = count + digit;

      }
      System.out.println("count of digits = " + count);

    /*
      while(num > 0)
      {
      num = num % 10
      count ++;
      num = num / 10;
      }
     */

     // without using modulus

     
      sc.close();

    }
}
