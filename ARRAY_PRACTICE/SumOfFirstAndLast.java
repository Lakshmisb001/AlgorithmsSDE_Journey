
public class SumOfFirstAndLast {

    static int sumOfFirstAndLast(int[] arr) {

        // Get the first element
        int first = arr[0];

        // Get the last element
        int last = arr[arr.length - 1];

        // Add the first and last elements
        int sum = first + last;

        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println(sumOfFirstAndLast(arr));
    }
}
