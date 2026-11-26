
public class SignChange {

    static int signChange(int[] arr) {

        int count = 0;

        // Compare each element with the next element
        for (int i = 0; i < arr.length - 1; i++) {

            // Positive followed by negative, or negative followed by positive
            if ((arr[i] > 0 && arr[i + 1] < 0) ||
                (arr[i] < 0 && arr[i + 1] > 0)) {

                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {3, -2, -5, 4, 6, -1};

        System.out.println(signChange(arr));
    }
}
