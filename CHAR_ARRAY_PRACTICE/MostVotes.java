
package CHAR_ARRAY_PRACTICE;

public class MostVotes {

    /*
     Question:
     Given votes from three polling booths, count the votes
     for candidates A and B.

     Return:
     'A' if A has more votes.
     'B' if B has more votes.
     'T' if both have equal votes.

     Ignore characters other than 'A' and 'B'.
    */

    static char mostVotes(char[] a1, char[] a2, char[] a3) {

        // Check for null arrays
        if (a1 == null || a2 == null || a3 == null) {
            return '\0';
        }

        int countOfA = 0;
        int countOfB = 0;

        // Count votes in the first array
        for (int i = 0; i < a1.length; i++) {
            if (a1[i] == 'A' || a1[i] == 'B') {
                if (a1[i] == 'A') {
                    countOfA++;
                } else {
                    countOfB++;
                }
            }
        }

        // Count votes in the second array
        for (int i = 0; i < a2.length; i++) {
            if (a2[i] == 'A' || a2[i] == 'B') {
                if (a2[i] == 'A') {
                    countOfA++;
                } else {
                    countOfB++;
                }
            }
        }

        // Count votes in the third array
        for (int i = 0; i < a3.length; i++) {
            if (a3[i] == 'A' || a3[i] == 'B') {
                if (a3[i] == 'A') {
                    countOfA++;
                } else {
                    countOfB++;
                }
            }
        }

        // Decide the winner
        if (countOfA == countOfB) {
            return 'T';
        } else if (countOfA > countOfB) {
            return 'A';
        } else {
            return 'B';
        }
    }

    public static void main(String[] args) {

        // Test Case 1 - A wins
        char[] a1 = {'A', 'B', 'A'};
        char[] a2 = {'B', 'A'};
        char[] a3 = {'A'};
        System.out.println(mostVotes(a1, a2, a3));

        // Test Case 2 - B wins
        char[] b1 = {'B', 'B'};
        char[] b2 = {'A'};
        char[] b3 = {'B', 'A'};
        System.out.println(mostVotes(b1, b2, b3));

        // Test Case 3 - Tie
        char[] c1 = {'A', 'B'};
        char[] c2 = {'A', 'B'};
        char[] c3 = {};
        System.out.println(mostVotes(c1, c2, c3));

        // Test Case 4 - Ignore invalid characters
        char[] d1 = {'A', 'C', 'B'};
        char[] d2 = {'A', 'X'};
        char[] d3 = {'B', 'A'};
        System.out.println(mostVotes(d1, d2, d3));

        // Test Case 5 - All arrays empty
        char[] e1 = {};
        char[] e2 = {};
        char[] e3 = {};
        System.out.println(mostVotes(e1, e2, e3));

        // Test Case 6 - Null input
        char[] f1 = null;
        char[] f2 = {'A'};
        char[] f3 = {'B'};

        char result = mostVotes(f1, f2, f3);

        if (result == '\0') {
            System.out.println("Invalid input");
        } else {
            System.out.println(result);
        }
    }
}
