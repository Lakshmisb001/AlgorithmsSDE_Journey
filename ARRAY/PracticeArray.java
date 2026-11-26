//package ARRAY;
import java.util.*;
public class PracticeArray {
     boolean isArraySorted(int[] arr ,int n)
    {
       boolean isSort = true;
      for(int i = 0 ; i < n-1 ; i++)
      {
        if(arr[i] > arr[i+1])
        {   
            isSort = false;
            break;
            
        }
      }
      return isSort;
      
    }

    static void ReversingArray(int[] arr , int n)
    {
      int Left = 0;
      int Right = n-1;
      while(Left < Right)
      {
        int temp = arr[Left];
        arr[Left] = arr[Right];
        arr[Right] = temp ;
        Left ++;
        Right --;
      }
      for(int i = 0 ; i < n ; i++)
        {
         System.out.println(arr[i]);
        }
      

    }

    static void FindingLargestAndSecondLargest(int[] arr , int n)
    {
       int Largest = arr[0];
       int SecondLargest = arr[1];
       if(Largest < SecondLargest)
       { 
         int temp = Largest;
         Largest = SecondLargest;
         SecondLargest = temp;
        }
        for(int i = 0 ; i < n ; i++)
        {
            if(arr[i] > Largest)
            {
                
                SecondLargest = Largest;
                Largest = arr[i];
            }
        }
        System.out.println("Largest number in given array is " + Largest);
        
        System.out.println("SecondLargest number in given array is " + SecondLargest);
        

    }
     
    static void FindingMaxInArray(int[] arr , int n)
    {  
        int max = arr[0];
        for(int i = 0 ; i < n ;i++)
    {
        
        if(max < arr[i])
        {
            max = arr[i];
        }
    }
      System.out.println("max value in array is " + max);
    }

    static void FindingMinInArray(int[] arr , int n)
    {  
        int min = arr[0];
        for(int i = 0 ; i < n ;i++)
    {
        
        if(min > arr[i])
        {
            min = arr[i];
        }
    }
      System.out.println("min value in array is " + min);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n= sc.nextInt();
        System.out.println("Enter the matrix");
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr [i] = sc.nextInt();
        }
        FindingMaxInArray(arr,n);
        FindingMinInArray(arr,n);
        FindingLargestAndSecondLargest(arr , n);
        
        PracticeArray obj = new PracticeArray();
        System.out.println(obj.isArraySorted(arr ,n));
        ReversingArray(arr , n);

    }
}
