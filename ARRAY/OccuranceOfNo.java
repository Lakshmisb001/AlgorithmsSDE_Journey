//package ARRAY;

import java.util.Scanner;

public class OccuranceOfNo {
    
     int RepetedNo(int[] arr ,int num)
     {  
        int count = 0;
        for(int x : arr)
        {
           if(x == num)
           {
            count++;
           }
        }
        return count;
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

        System.out.println("Enter the one element of array");
        int num = sc.nextInt();

        OccuranceOfNo obj = new OccuranceOfNo();
         
        System.out.println("repetedly occured number is " + obj.RepetedNo(arr , num));

    }
}
