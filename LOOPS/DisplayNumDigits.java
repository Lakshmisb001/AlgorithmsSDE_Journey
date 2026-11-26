package LOOPS;
import java.util.*;
public class DisplayNumDigits
 {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the number");
      int num = sc.nextInt();

      while(num > 0) // 54321 > 0 // 5432 //543 //54 // 5
      {
        int digit = num % 10; //1 // 2 // 3 // 4 // 5
        num = num/10; // 5432 // 543 //54 // 5 //0
        System.out.println(digit); //1
      }
       System.out.println(num); // 0
       System.out.println("Loop ends if num = 0");
       sc.close();
    }
}
