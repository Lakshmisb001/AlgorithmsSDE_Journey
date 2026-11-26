package LeftToRight;
import java.util.Scanner;
import java.util.Arrays;

public class FarwardLtoR {
    
   // 1. Sum of all elements
    static int getSum(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        return sum;
    }

    // 2. Find maximum element
    static int getMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

    // 3. Find minimum element
    static int getMin(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }

        return min;
    }

    // 4. Count zeros
    static int getCountOfZeros(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                count++;
            }
        }

        return count;
    }

    // 5. Separate positive and negative numbers
    // result[0] = positive array
    // result[1] = negative array
    // Zero is ignored
    static int[][] separateNumbers(int[] arr) {
        int positiveCount = 0;
        int negativeCount = 0;

        // Count positive and negative numbers
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positiveCount++;
            } else if (arr[i] < 0) {
                negativeCount++;
            }
        }

        int[] positive = new int[positiveCount];
        int[] negative = new int[negativeCount];

        int p = 0;
        int n = 0;

        // Store the numbers in separate arrays
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positive[p] = arr[i];
                p++;
            } else if (arr[i] < 0) {
                negative[n] = arr[i];
                n++;
            }
        }

        return new int[][] {positive, negative};
    }

    // 6. Rearrange negatives first using two pointers
    // The original array is modified
    static void rearrangeNegativesFirst(int[] arr) {
        int j = arr.length - 1;

        for (int i = 0; i < j; i++) {
            if (arr[i] >= 0) {
                while (i < j && arr[j] >= 0) {
                    j--;
                }

                if (i < j) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    // 7. LeetCode 1929: Concatenation of Array
    static int[] getConcatenation(int[] nums) {
        int[] newarr = new int[2 * nums.length];

        for (int i = 0; i < nums.length; i++) {
            newarr[i] = nums[i];
            newarr[i + nums.length] = nums[i];
        }

        return newarr;
    }

    // 8. LeetCode 1480: Running Sum of 1D Array
    static int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            result[i] = sum;
        }

        return result;
    }

    // Main method
    
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the size of the array:");
    int size = sc.nextInt();

    if (size <= 0) {
        System.out.println("Size must be greater than zero.");
        sc.close();
        return;
    }

    int[] arr = new int[size];

    System.out.println("Enter array elements:");

    for (int i = 0; i < arr.length; i++) {
        arr[i] = sc.nextInt();
    }

    // Call only the method you want

    System.out.println("Sum = " + getSum(arr));

    // System.out.println("Maximum = " + getMax(arr));

    // System.out.println("Minimum = " + getMin(arr));

    // System.out.println("Zero count = " + getCountOfZeros(arr));

    // int[][] result = separateNumbers(arr);
    // System.out.println("Positive = " + Arrays.toString(result[0]));
    // System.out.println("Negative = " + Arrays.toString(result[1]));

    // rearrangeNegativesFirst(arr);
    // System.out.println("Rearranged = " + Arrays.toString(arr));

    // int[] concatenated = getConcatenation(arr);
    // System.out.println("Concatenated = " + Arrays.toString(concatenated));

    // int[] running = runningSum(arr);
    // System.out.println("Running sum = " + Arrays.toString(running));

    sc.close();
}

}


