import java.util.Scanner;

public class SwapElements
{
    static void SwapArray(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return;
        }

        int left = 0;
        int right = nums.length - 1;

        while (left < right)
        {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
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

        SwapArray(nums);

        System.out.println("Array after swapping:");

        for (int i = 0; i < nums.length; i++)
        {
            System.out.print(nums[i] + " ");
        }

        sc.close();
    }
}