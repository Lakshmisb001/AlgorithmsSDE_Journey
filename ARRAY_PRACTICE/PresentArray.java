
public class PresentArray {

    // Question:
    // Return the numbers in the first array that are not present
    // in the second array.
    //
    // Input:  a1 = {1, 4, 6, 8, 10}
    //         a2 = {4, 8, 12}
    //
    // Output: {1, 6, 10}

    static int[] presentArray(int[] a1, int[] a2) {

        // Check whether either array is null
        if (a1 == null || a2 == null) {
            return new int[0];
        }

        // Create an array to store the answer
        int[] result = new int[a1.length];

        // k represents the position where the next result is stored
        int k = 0;

        // Traverse each element of the first array
        for (int i = 0; i < a1.length; i++) {

            // Assume the current element is not present in a2
            boolean found = false;

            // Search for the current element in the second array
            for (int j = 0; j < a2.length; j++) {

                // If the element is found in a2
                if (a1[i] == a2[j]) {
                    found = true;
                    break; // Stop searching for this element
                }
            }

            // If the element is not present in a2, store it
            if (!found) {
                result[k] = a1[i];
                k++;
            }
        }

        // Create an array containing only the valid results
        int[] finalResult = new int[k];

        // Copy the valid elements into the correctly sized array
        for (int i = 0; i < k; i++) {
            finalResult[i] = result[i];
        }

        // Return the final array
        return finalResult;
    }

    public static void main(String[] args) {

        int[] a1 = {1, 4, 6, 8, 10};
        int[] a2 = {4, 8, 12};

        int[] result = presentArray(a1, a2);

        // Print the result array
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
