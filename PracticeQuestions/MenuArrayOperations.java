import java.util.Scanner;

public class MenuArrayOperations {

    static void display(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int sum(int[] arr)
    {
        int total = 0;

        for(int i = 0; i < arr.length; i++)
        {
            total = total + arr[i];
        }

        return total;
    }

    static int maximum(int[] arr)
    {
        int max = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("\n1. Display Array");
        System.out.println("2. Sum");
        System.out.println("3. Maximum");
        System.out.println("Enter your choice:");

        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                display(arr);
                break;

            case 2:
                System.out.println("Sum = " + sum(arr));
                break;

            case 3:
                System.out.println("Maximum = " + maximum(arr));
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}