
public class GetBigElementInArray {

    static int[] getBigElementInArray(int[] a1, int[] a2) {

        // Check whether either array is null
        if (a1 == null || a2 == null) {
            return null;
        }

        // Both arrays must have the same length
        if (a1.length != a2.length) {
            return null;
        }

        // Create a new array to store the bigger elements
        int[] result = new int[a1.length];

        // Compare elements at the same position
        for (int i = 0; i < a1.length; i++) {

            if (a1[i] >= a2[i]) {
                result[i] = a1[i];
            } else {
                result[i] = a2[i];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Test 1: Normal case
        int[] a1 = {10, 20, 30, 40};
        int[] a2 = {15, 18, 35, 25};
        int[] result = getBigElementInArray(a1, a2);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        // Output: 15 20 35 40
    }
}
