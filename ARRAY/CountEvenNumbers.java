import java.util.Scanner;

public class CountEvenNumbers
{
    static int CountEvenNum(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return -1;
        }

        int count = 0;

        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] % 2 == 0)
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < nums.length; i++)
        {
            nums[i] = sc.nextInt();
        }

        int result = CountEvenNum(nums);

        System.out.println("Number of even elements: " + result);

        sc.close();
    }
}