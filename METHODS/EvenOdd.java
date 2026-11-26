package METHODS;
import java.util.*;

public class EvenOdd
 {

    // // 1> static - void method

    // static void CheckEvenOdd(int n)
    // {
    //    if(n % 2 == 0)
    //     System.out.println("Even");
    //    else
    //     System.out.println("Odd");
    // }
    // public static void main(String[] args)
    // {  //take input and call
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   CheckEvenOdd(x);
    // }


        // 2> static - Non Void
    
    // static boolean isEven(int n)
    // {   

    //   return n % 2 == 0;

    // }
    // public static void main(String[] args)
    // {  //take input and call
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   boolean result = isEven(x);
    //   System.out.println(result);
      
    // }
    

    // 3> Instance - Void 

    //    static void CheckEvenOdd(int n)
    // {
    //    if(n % 2 == 0)
    //     System.out.println("Even");
    //    else
    //     System.out.println("Odd");
    // }
    // public static void main(String[] args)
    // {  //take input and call
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   EvenOdd O = new EvenOdd();
    //   O.CheckEvenOdd(x);
    // }


    // 4> i> Instance - Non Void ,using returning the String

    //   String EO(int a)
    // {   
    //     if(a%2 == 0)
    //         return "even";
    //     else
    //         return "odd";
    // }
    // public static void main(String[] args)
    // {
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   EvenOdd O = new EvenOdd();
    //   String Status = O.EO(x);
    //   System.out.println(Status);
    // }


    // 5> ii> Instance - Non Void ,using returning the boolean

      Boolean isEven(int a)
    {   
        return a % 2 == 0 ;
    }

    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int x = sc.nextInt();
      EvenOdd O = new EvenOdd();
      boolean result = O.isEven(x);
      System.out.println(result);

      sc.close();
    }

}
