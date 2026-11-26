package METHODS;
import java.util.*;
public class SquareOfNum
 {
    // static void square(int a)
    // {
    //     int b = a*a;
    //     System.out.println(b);
    // }
    // public static void main(String[] args)
    // {
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   square(x);
    // }


    // Instance method 



     int square(int a)
    {
        return a*a;
    }
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int x = sc.nextInt();

      SquareOfNum O = new SquareOfNum();
       int num = O.square(x);
       System.out.println(num);
       sc.close();
    }








}
