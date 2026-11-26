
import java.util.Arrays;

public class SumOfEveryElement {

    static int[] sumOfEveryElement(int[] arr) {

        // If the array is null, return null
        if (arr == null) {
            return null;
        }

        // Create a new array of the same length
        int[] result = new int[arr.length];

        // Traverse each element
        for (int i = 0; i < arr.length; i++) {

            int sum = 0;
            int num = arr[i];

            // Handle negative numbers
            if (num < 0) {
                num = -num;
            }

            // Calculate the sum of digits
            while (num > 0) {

                int digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }

            // Store the digit sum in the new array
            result[i] = sum;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {123, 45, 9, 0, -123};

        int[] result = sumOfEveryElement(arr);

        if (result == null) {
            System.out.println("Array is null");
        } else {
            System.out.println(Arrays.toString(result));
        }
    }
}
