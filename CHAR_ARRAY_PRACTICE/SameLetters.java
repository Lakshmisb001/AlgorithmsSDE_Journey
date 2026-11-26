package CHAR_ARRAY_PRACTICE;
public class SameLetters {

    /*
    Question:
    Return true if both arrays contain exactly the same
    characters, in any order.
    Return false if they contain different characters
    or different numbers of repeated characters.

    Input 1: {'s', 'i', 'l', 'e', 'n', 't'}
            {'l', 'i', 's', 't', 'e', 'n'}
    Output: true

    Input 2: {'a', 'a', 'b'}
            {'a', 'b', 'b'}
    Output: false
    */

    static boolean isSameLetters(char[] a1, char[] a2) {

        if (a1 == null || a2 == null) {
            return false;
        }

        if (a1.length != a2.length) {
            return false;
        }

        // Remember which positions in a2 are already matched
        boolean[] used = new boolean[a2.length];

        for (int i = 0; i < a1.length; i++) {

            boolean found = false;

            for (int j = 0; j < a2.length; j++) {

                // Match the character only if its position is unused
                if (a1[i] == a2[j] && used[j] == false) {

                    used[j] = true;
                    found = true;
                    break;
                }
            }

            // If this character was not found, arrays are different
            if (found == false) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        // Test 1: Same characters without duplicates
        char[] a1 = {'s', 'i', 'l', 'e', 'n', 't'};
        char[] a2 = {'l', 'i', 's', 't', 'e', 'n'};

        System.out.println(isSameLetters(a1, a2)); // true

        // Test 2: Duplicates are present, but counts are different
        char[] a3 = {'a', 'a', 'b'};
        char[] a4 = {'a', 'b', 'b'};

        System.out.println(isSameLetters(a3, a4)); // false

        // Test 3: Duplicates are present and counts are the same
        char[] a5 = {'a', 'a', 'b'};
        char[] a6 = {'b', 'a', 'a'};

        System.out.println(isSameLetters(a5, a6)); // true
    }
}
