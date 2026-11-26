package METHODS;
import java.util.*;
public class CountDigit {

    // static void digit(int a)
    // {
    //     int count = 0;
    //     while(a > 0)
    //     {
    //         int Digit = a%10;
    //         count++;
    //         a = a/10;

    //     }
    //     System.out.println(count); 
    // }
    // public static void main(String[] args)
    // {
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   digit(x);
    // }


    // Instance method

      int digit(int a)
    {
        int count = 0;
        while(a > 0)
        {
            int Digit = a%10;
            count++;
            a = a/10;

        }
        return count; 
    }
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int x = sc.nextInt();
      CountDigit O = new CountDigit();

       int Count= O.digit(x);
       System.out.println(Count);
       sc.close();
    }
}
