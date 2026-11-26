
public class NegativeReplacedByZero {

    static int[] negativeReplacedByZero(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            // If the number is negative, replace it with 0
            if (arr[i] < 0) {
                arr[i] = 0;
            }
        }

        // Return the modified array
        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {5, -3, 8, -1, 0};

        int[] result = negativeReplacedByZero(arr);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
