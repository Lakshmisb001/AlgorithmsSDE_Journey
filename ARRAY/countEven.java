//package ARRAY;
import java.util.*;
public class countEven {

    static int evenCount(int...nums)
    {
      int count = 0;
      for(int n : nums)
      {
        if(n % 2 == 0)
        {
            count++;
        }
      }
      return count;
    }
    public static void main(String[] args)
    {  
        System.out.println("Even numbers are " +evenCount(10,15,20,25,30));

    }
}
