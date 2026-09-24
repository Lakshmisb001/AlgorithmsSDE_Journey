package ARRAY;
import java.util.*;
public class ForEachDemo {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array");
        int n = sc.nextInt();

        int a[]  = new int[n];

        System.out.println("Enter " + n + " elements");
        for(int i = 0 ; i < n ; i++)
        {
            a[i] = sc.nextInt();
        }

        ForEachDemo obj = new ForEachDemo();
        /* 
          System.out.println("original array");
          obj.display(a);
         
          obj.modifyUsingForEach(a);
          System.out.println("array after modifyUsingForEach");
          obj.display(a);

          obj.modifyUsingFor(a);
          System.out.println("array after modifyUsingFor");
          obj.display(a);
         */




        


    }
}
