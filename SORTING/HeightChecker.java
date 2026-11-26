
import java.util.Arrays;

public class HeightChecker {

    public static int heightChecker(int[] heights) {

        int[] expected = new int[heights.length];

        // Method 1: Copy using a for loop (no built-in copy method)
        for (int i = 0; i < heights.length; i++) {
            expected[i] = heights[i];
        }

        // Method 2: Copy using clone() instead of the for loop above
        // int[] expected = heights.clone();

        // Sort expected using Bubble Sort
        for (int i = 0; i < expected.length; i++) {
            for (int j = 0; j < expected.length - 1; j++) {

                if (expected[j] > expected[j + 1]) {
                    int temp = expected[j];
                    expected[j] = expected[j + 1];
                    expected[j + 1] = temp;
                }
            }
        }

        System.out.println("Original heights: " + Arrays.toString(heights));
        System.out.println("Expected heights: " + Arrays.toString(expected));

        int count = 0;

        for (int k = 0; k < expected.length; k++) {
            if (expected[k] != heights[k]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] heights = {1, 1, 4, 2, 1, 3};

        int result = heightChecker(heights);

        System.out.println("Number of mismatched indices: " + result);
    }
}