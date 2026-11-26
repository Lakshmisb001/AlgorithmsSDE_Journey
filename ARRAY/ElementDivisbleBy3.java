//package ARRAY;

import java.util.Scanner;

public class ElementDivisbleBy3 {

    void numby3(int[] arr)
    {
        for(int x : arr)
        {
            if(x % 3 == 0)
            {
                System.out.println(x);
            }
        }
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
        ElementDivisbleBy3 obj = new ElementDivisbleBy3();
        obj.numby3(arr);
    }
}
