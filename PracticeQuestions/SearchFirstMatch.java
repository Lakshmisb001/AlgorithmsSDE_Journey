import java.util.*;
public class SearchFirstMatch {
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the array");
      int[] arr = new int[5];

        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
         int target = 20;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == target)
                System.out.println("target fount at index " + i);
            else
                System.out.println("target Not Found");
        }
       


    }
}
