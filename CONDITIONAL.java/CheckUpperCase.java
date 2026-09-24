//package CONDITIONAL.java;
import java.util.*;
public class CheckUpperCase
 {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Charcter ");
      char ch = sc.next().charAt(0);
      if(ch >= 'A' && ch <= 'Z')
      {
        System.out.println("UpperCase ");
      }
      else
      {
        System.out.println("LowerCase");
      }


    }
}
