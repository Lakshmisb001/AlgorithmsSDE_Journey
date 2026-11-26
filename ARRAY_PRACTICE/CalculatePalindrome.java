
public class CalculatePalindrome {

    static int calculatePalindrome(int[] arr) {

        int count = 0;

        // Traverse each number in the array
        for (int i = 0; i < arr.length; i++) {

            int temp = arr[i];  // Store the original number
            int num = arr[i];   // Use num to reverse the number
            int reverse = 0;

            // Reverse the number digit by digit
            while (num > 0) {

                int digit = num % 10;  // Get the last digit

                reverse = reverse * 10 + digit;

                num = num / 10;  // Remove the last digit
            }

            // Compare original number with reversed number
            if (temp == reverse) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {121, 45, 7, 1331, 80};

        System.out.println(calculatePalindrome(arr));
    }
}
