//package ARRAY;

import java.util.Scanner;

public class ForEachDemo {

    static void modifyUsingForEach(int a[])
    {
        for(int x : a)
        {
            x = x * 10;
        }
    }

    static void modifyUsingFor(int a[])
    {
        for(int i = 0; i < a.length; i++)
        {
            a[i] = a[i] * 10;
        }
    }

    static void display(int a[])
    {
        for(int x : a)
        {
            System.out.print(x + " ");
        }

        System.out.println();
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter " + n + " elements");

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Original array");
        display(a);

        modifyUsingForEach(a);

        System.out.println("Array after modifyUsingForEach");
        display(a);

        modifyUsingFor(a);

        System.out.println("Array after modifyUsingFor");
        display(a);

        sc.close();
    }
}