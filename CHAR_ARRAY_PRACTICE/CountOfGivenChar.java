package CHAR_ARRAY_PRACTICE;

public class CountOfGivenChar {

    static int countOfGivenChar(char[] a, char givenChar) {

        int count = 0;

        if (a == null) {
            return 0;
        }

        for (int i = 0; i < a.length; i++) {

            // Compare each character with the given character
            if (a[i] == givenChar) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        char[] a = {'b', 'd', 'n', 'd', 'n', 'a', 'a'};

        System.out.println(countOfGivenChar(a, 'a'));
    }
}
