public class AverageOfArrays {

    // Question: Given three arrays, return the average of each array
    // as a new array.

    static double[] averageOfArrays(int[] a1, int[] a2, int[] a3) {

        // Check whether any array is null or empty
        if (a1 == null || a2 == null || a3 == null ||
            a1.length == 0 || a2.length == 0 || a3.length == 0) {
            return new double[0];
        }

        // Variables to store the sums of the three arrays
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;

        // Calculate the sum of the first array
        for (int i = 0; i < a1.length; i++) {
            sum1 += a1[i];
        }

        // Calculate the sum of the second array
        for (int i = 0; i < a2.length; i++) {
            sum2 += a2[i];
        }

        // Calculate the sum of the third array
        for (int i = 0; i < a3.length; i++) {
            sum3 += a3[i];
        }

        // Calculate the average of each array
        double avg1 = (double) sum1 / a1.length;
        double avg2 = (double) sum2 / a2.length;
        double avg3 = (double) sum3 / a3.length;

        // Store all three averages in a new array
        double[] result = new double[3];

        result[0] = avg1;
        result[1] = avg2;
        result[2] = avg3;

        return result;
    }

    public static void main(String[] args) {

        int[] a1 = {10, 20, 30};
        int[] a2 = {5, 10, 15, 20};
        int[] a3 = {12, 18, 24};

        double[] result = averageOfArrays(a1, a2, a3);

        // Print the averages
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }
}