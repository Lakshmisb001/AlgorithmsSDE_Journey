
public class GetInfoOfDailySteps {

    static int[] getInfoOfDailySteps(int[] arr) {

        int count = 0;       // Counts days with more than 10,000 steps
        int best = arr[0];   // Initially, assume the first day is the best

        for (int steps : arr) {

            // Check whether this day's steps exceed 10,000
            if (steps > 10000) {
                count++;
            }

            // Check whether this day has the highest steps so far
            if (steps > best) {
                best = steps;
            }
        }

        // Return an array containing the count and best step count
        return new int[] { count, best };
    }

    public static void main(String[] args) {

        int[] arr = {8000, 12000, 10500, 9000, 15000};

        int[] result = getInfoOfDailySteps(arr);

        System.out.println("Days above 10,000 steps: " + result[0]);
        System.out.println("Best day's steps: " + result[1]);
    }
}
