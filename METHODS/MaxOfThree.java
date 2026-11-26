package METHODS;

import java.util.Scanner;

public class MaxOfThree {
    
    // static void max(int a,int b,int c )
    // {
    //     if( a > b && a > c){
    //     System.out.println("a is larger that is " + a);
    //     }
    //     else if (a < b && b > c) {
    //        System.out.println("b is larger that is " + b); 
    //     }
    //     else{
    //         System.out.println("c is larger that is "+c);
    //     }
    // }
    // public static void main(String[] args)
    // {
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter the num");
    //   int x = sc.nextInt();
    //   int y = sc.nextInt();
    //   int z = sc.nextInt();
    //   max(x,y,z);
    // }


    // Instance Method


        String max(int a,int b,int c )
    {
        if( a > b && a > c){
          return "a " + a;
        }
        else if (a < b && b > c) {
           return "b " + b; 
        }
        else{   
           return "c " + c;
        }
    }
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int x = sc.nextInt();
      int y = sc.nextInt();
      int z = sc.nextInt();
      MaxOfThree O = new MaxOfThree();
      String Status = O.max(x,y,z);
      System.out.println("Larger number is " + Status);
       sc.close();
    }
}
