//package ARRAY;

import java.util.Scanner;

// count of negative,positive,and zero elements in array
public class CountOfPNZ {

        int[] count(int[] arr){

        int zeroCount = 0;
        int negativeCount = 0;
        int positiveCount = 0;
        for(int x : arr)
        {
            if(x == 0)
            {
                zeroCount++;
                
            }
            
            else if(x > 0)
            {
                positiveCount++;
                
            }
            else
            {
               negativeCount++; 
               
            }

        }

      return new int[]{zeroCount, positiveCount, negativeCount};


    }
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        System.out.println("Enter the Array elements");
        int[] arr = new int[size];
        for(int i = 0 ; i < size ;i++)
        {
             arr[i] = sc.nextInt();
        }
        
        CountOfPNZ obj = new CountOfPNZ();
        int[] result = obj.count(arr);

        System.out.println("Zeros = " + result[0]);
        System.out.println("Positives = " + result[1]);
        System.out.println("Negatives = " + result[2]);
       
    }
}
