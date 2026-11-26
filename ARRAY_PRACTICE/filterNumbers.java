public class filterNumbers {
// Question:
// Return all numbers that are greater than 50 and less than 100.
// Input:  [45, 67, 100, 52, 99, 120, 50]
// Output: [67, 52, 99]

public static int[] FilterNumbers(int[] arr) {

    // First traversal: Count matching numbers
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > 50 && arr[i] < 100) {
            count++;
        }
    }

    // Create an array with the exact required size
    int[] nums = new int[count];

    // Second traversal: Store matching numbers
    int RI = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > 50 && arr[i] < 100) {
            nums[RI] = arr[i];
            RI++;
        }
    }

    return nums;
}

public static void main(String[] args) {

    int[] arr = {45, 67, 100, 52, 99, 120, 50};

    int[] result = FilterNumbers(arr);

    System.out.print("Numbers greater than 50 and less than 100: ");

    for (int i = 0; i < result.length; i++) {
        System.out.print(result[i] + " ");
    }
}


}
