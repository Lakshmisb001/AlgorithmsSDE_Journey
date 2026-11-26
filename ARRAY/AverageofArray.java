//package ARRAY;
import java.util.*;
public class AverageofArray {

    int Average(int[] arr)
    {   int sum = 0;
        for(int x : arr)
        {
            sum = sum + x;
        }
       int  Average = sum/arr.length;
       return Average;
    }
    public static void main(String[] args)
    {   
        // taking array from userinput

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        System.out.println("Enter the Array elements");
        int[] arr = new int[size];
        for(int i = 0 ; i < size ;i++)
        {
             arr[i] = sc.nextInt();
        }

        // next procedure till now it is taking userinput of array
        AverageofArray obj = new AverageofArray();
        System.out.println(obj.Average(arr));

        sc.close();
    }
}
