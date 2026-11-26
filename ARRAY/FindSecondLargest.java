//package ARRAY;

import java.util.Scanner;

public class FindSecondLargest {

    int[] secondLarge(int[] arr)
    {
        int firstLargest = arr[0];
        int secondLargest = arr[1];

        if(firstLargest < secondLargest)
        {
            int temp = firstLargest;
            firstLargest = secondLargest;
            secondLargest = temp;
        }

        for(int x : arr)
        {
            if(x > firstLargest)
            {
                secondLargest = firstLargest;
                firstLargest = x;
            }
            else if(x > secondLargest && x != firstLargest)
            {
                secondLargest = x;
            }
        }

        return new int[]{firstLargest, secondLargest};
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");

        int size = sc.nextInt();

        System.out.println("Enter the Array elements");

        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        FindSecondLargest obj = new FindSecondLargest();

        int[] result = obj.secondLarge(arr);

        System.out.println("First largest = " + result[0]);
        System.out.println("Second largest = " + result[1]);
    }
}