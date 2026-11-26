public class TransformOddEven {

    // Return a new array where every odd number is doubled and every even number is halved.
    // Input: [4, 7, 10, 3]
    // Output: [2, 14, 5, 6]

    static int[] transformOddEven(int[] arr) {
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                result[i] = arr[i] * 2;
            } else {
                result[i] = arr[i] / 2;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 7, 10, 3};

        int[] result = transformOddEven(arr);

        System.out.print("[");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}