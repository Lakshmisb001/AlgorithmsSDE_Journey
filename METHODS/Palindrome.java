package METHODS;
import java.util.*;
public class Palindrome {
    
    // static void Pa(int a)
    // {
    //     int temp = a;
    //     int reverse = 0;
    //     while(a > 0)
    //     {
    //        int  digit = a % 10;
    //        reverse = reverse * 10 + digit;
    //        a = a / 10 ;

    //     }
    //     if(temp == reverse)
    //         System.out.println("palindrome");
    //     else
    //         System.out.println(" Not palindrome");
    // }
    // public static void main(String[] args)
    // {
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   Pa(x);
    // }


    // Instance method

         String Pa(int a)
    {
        int temp = a;
        int reverse = 0;
        while(a > 0)
        {
           int  digit = a % 10;
           reverse = reverse * 10 + digit;
           a = a / 10 ;

        }
        if(temp == reverse)
            return "Palindrome";
        else
            return " Not Palindrome";
    }
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int x = sc.nextInt();
      Palindrome O = new Palindrome();
      String c = O.Pa(x);
      System.out.println(c);

      sc.close();
    } 



}
