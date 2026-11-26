public class NumberClosestToAverage {

    // Question: Return the number that is closest to the average of the array.
    // Input: [2, 9, 4, 15]
    // Output: 9

    static int closestNumToAverageOfArray(int[] a) {

        int sum = 0; 

        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i]; 
        }

        
        double average = (double) sum / a.length;

        // Initially assume the first element is the closest number
        int closest = a[0];

        // Find the distance between the first element and the average
        double difference = average - a[0];

        // If the difference is negative, make it positive
        if (difference < 0) {
            difference = -difference;  // if differnce is  negative -(-1.5) = 1.5
        }

        for (int i = 1; i < a.length; i++) {

            // Calculate the distance between the current element and average
            double currentDifference = average - a[i];

            // Convert a negative difference into a positive distance
            if (currentDifference < 0) {
                currentDifference = -currentDifference;
            }

            // If the current element is closer than the previous closest,
            // update the smallest distance and the closest number
            if (currentDifference < difference) {
                difference = currentDifference;
                closest = a[i];
            }
        }

        // Return the actual array element closest to the average
        return closest;
    }

    public static void main(String[] args) {

        // Create the input array
        int[] a = {2, 9, 4, 15};

        // Call the method and print the closest number
        System.out.println(closestNumToAverageOfArray(a));
    }
}