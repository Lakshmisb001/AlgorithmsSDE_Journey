
public class CompareMarks {

    static int compareMarks(int[] raviMarks, int[] sitaMarks) {

        // Check whether either array is null
        if (raviMarks == null || sitaMarks == null) {
            return -1; // Invalid input
        }

        // Check whether both arrays have the same length
        if (raviMarks.length != sitaMarks.length) {
            return -1; // Invalid input
        }

        int count = 0;

        // Compare marks subject by subject
        for (int i = 0; i < raviMarks.length; i++) {

            // Count if Ravi scored more than Sita
            if (raviMarks[i] > sitaMarks[i]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        // Test 1: Normal case
        int[] ravi1 = {78, 65, 90, 55, 82};
        int[] sita1 = {70, 80, 85, 60, 82};
        System.out.println(compareMarks(ravi1, sita1)); // 2

        // Test 2: Ravi scores more in every subject
        int[] ravi2 = {90, 85, 95};
        int[] sita2 = {70, 75, 80};
        System.out.println(compareMarks(ravi2, sita2)); // 3

        // Test 3: Ravi scores less in every subject
        int[] ravi3 = {40, 50, 60};
        int[] sita3 = {70, 80, 90};
        System.out.println(compareMarks(ravi3, sita3)); // 0

        // Test 4: All marks are equal
        int[] ravi4 = {80, 70, 90};
        int[] sita4 = {80, 70, 90};
        System.out.println(compareMarks(ravi4, sita4)); // 0

        // Test 5: Empty arrays
        int[] ravi5 = {};
        int[] sita5 = {};
        System.out.println(compareMarks(ravi5, sita5)); // 0

        // Test 6: One subject
        int[] ravi6 = {95};
        int[] sita6 = {85};
        System.out.println(compareMarks(ravi6, sita6)); // 1

        // Test 7: Zero marks
        int[] ravi7 = {0, 50, 100, 40};
        int[] sita7 = {0, 40, 100, 30};
        System.out.println(compareMarks(ravi7, sita7)); // 2

        // Test 8: Different array lengths
        int[] ravi8 = {80, 90, 70};
        int[] sita8 = {75, 85};
        System.out.println(compareMarks(ravi8, sita8)); // -1

        // Test 9: Null array
        int[] ravi9 = null;
        int[] sita9 = {70, 80};
        System.out.println(compareMarks(ravi9, sita9)); // -1

        // Test 10: Negative marks
        int[] ravi10 = {-10, -5, 20, -30};
        int[] sita10 = {-20, -5, 10, -40};
        System.out.println(compareMarks(ravi10, sita10)); // 3
    }
}
