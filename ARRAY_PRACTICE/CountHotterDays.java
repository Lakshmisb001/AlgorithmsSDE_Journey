
public class CountHotterDays {

    // Given a week of temperatures, return how many days were hotter than the day before.
    // Input: [30, 32, 31, 35, 36, 34, 37]
    // Output: 4

    static int countHotterDays(int[] temperatures) {
        int count = 0;

        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > temperatures[i - 1]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] temperatures = {30, 32, 31, 35, 36, 34, 37};

        System.out.println(countHotterDays(temperatures));
    }
}