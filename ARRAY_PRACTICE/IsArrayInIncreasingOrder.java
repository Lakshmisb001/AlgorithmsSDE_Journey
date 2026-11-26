
public class IsArrayInIncreasingOrder {

    static boolean isArrayInIncreasingOrder(int[] arr) {

        // An empty or single-element array is already in order
        for (int i = 0; i < arr.length - 1; i++) {

            // If the current number is greater than the next,
            // the array is not in increasing order
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        // All adjacent elements are in order
        return true;
    }

    public static void main(String[] args) {

        int[] arr = {2, 8, 9, 14};

        System.out.println(isArrayInIncreasingOrder(arr));
    }
}
