
public class MoneySaved {

    // Question:
    // Given the prices of the same items at Shop A and Shop B,
    // return how much money is saved by buying each item
    // at the cheaper shop instead of buying everything at Shop A.
    //
    // Input:
    // Shop A = {100, 200, 300, 400}
    // Shop B = {80, 250, 250, 350}
    //
    // Output: 70
    // Shop A total = 1000
    // Cheapest total = 930
    // Money saved = 1000 - 930 = 70

    static int moneySaved(int[] shopA, int[] shopB) {

        // Check whether either array is null
        if (shopA == null || shopB == null) {
            return -1;
        }

        // Both arrays must have the same length
        if (shopA.length != shopB.length) {
            return -1;
        }

        int sumOfShopA = 0;
        int sumOfLeast = 0;

        // Traverse both arrays and compare prices at the same position
        for (int i = 0; i < shopA.length; i++) {

            // Add the price from Shop A
            sumOfShopA += shopA[i];

            // Add the cheaper price to sumOfLeast
            if (shopA[i] <= shopB[i]) {
                sumOfLeast += shopA[i];
            } else {
                sumOfLeast += shopB[i];
            }
        }

        // Calculate the money saved compared with buying everything at Shop A
        int moneySaved = sumOfShopA - sumOfLeast;

        return moneySaved;
    }

    public static void main(String[] args) {

        // Test 1: Normal case
        System.out.println(moneySaved(
            new int[]{100, 200, 300, 400},
            new int[]{80, 250, 250, 350}
        )); // 70

        // Test 2: Shop A is cheaper for every item
        System.out.println(moneySaved(
            new int[]{10, 20, 30},
            new int[]{15, 25, 35}
        )); // 0

        // Test 3: Shop B is cheaper for every item
        System.out.println(moneySaved(
            new int[]{100, 200, 300},
            new int[]{80, 150, 250}
        )); // 120

        // Test 4: Equal prices
        System.out.println(moneySaved(
            new int[]{50, 60},
            new int[]{50, 60}
        )); // 0

        // Test 5: Empty arrays
        System.out.println(moneySaved(
            new int[]{},
            new int[]{}
        )); // 0

        // Test 6: One item
        System.out.println(moneySaved(
            new int[]{100},
            new int[]{70}
        )); // 30

        // Test 7: Zero prices
        System.out.println(moneySaved(
            new int[]{0, 50},
            new int[]{20, 30}
        )); // 20

        // Test 8: Different array lengths
        System.out.println(moneySaved(
            new int[]{100, 200},
            new int[]{80}
        )); // -1 (invalid input)

        // Test 9: Null array
        System.out.println(moneySaved(
            null,
            new int[]{10, 20}
        )); // -1 (invalid input)

        // Test 10: Negative prices
        System.out.println(moneySaved(
            new int[]{100, -20},
            new int[]{80, -10}
        )); // 20
    }
}
