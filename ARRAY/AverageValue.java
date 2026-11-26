import java.util.Scanner;

public class AverageValue
{
    static double AverageValueOfArray(int[] array)
    {
        if (array == null || array.length == 0)
        {
            return -1;
        }

        int sum = 0;

        for (int i = 0; i < array.length; i++)
        {
            sum = sum + array[i];
        }

        double averageValue;

        averageValue = (double) sum / array.length;

        return averageValue;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < array.length; i++)
        {
            array[i] = sc.nextInt();
        }

        double result = AverageValueOfArray(array);

        System.out.println("Average value: " + result);

        sc.close();
    }
}