package CHAR_ARRAY_PRACTICE;


/*
Question:
Count the number of words in a character array.
Spaces may be present at the beginning or end.
If the array contains only spaces or is empty, return 0.

Example:
Input:  {' ', 'I', ' ', 'l', 'o', 'v', 'e', ' ', 'J', 'a', 'v', 'a', ' '}
Output: 3
*/

public class NumberOfWordsInArray {

    static int numberOfWordsInArray(char[] a) {

        int count = 0;
        boolean hasWord = false;

        for (int i = 0; i < a.length; i++) {

            // Count spaces that separate words
            if (a[i] == ' ' && i < a.length - 1 && a[i + 1] != ' ') {

                // Ignore spaces at the beginning and end
                if (i == 0 || i == a.length - 1) {
                    continue;
                } else {
                    count++;
                }
            }

            // Check whether the array contains a word
            if (a[i] != ' ') {
                hasWord = true;
            }
        }

        // If all characters are spaces or the array is empty
        if (hasWord == false) {
            return 0;
        }

        // Number of words = spaces between words + 1
        return count + 1;
    }

    public static void main(String[] args) {

        // Test case
        char[] a = {' ', 'I', ' ', 'l', 'o', 'v', 'e', ' ', 'J', 'a', 'v', 'a', ' '};

        // Print the result in the terminal
        System.out.println(numberOfWordsInArray(a));
    }
}



