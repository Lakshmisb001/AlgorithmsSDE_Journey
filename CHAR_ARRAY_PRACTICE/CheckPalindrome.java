package CHAR_ARRAY_PRACTICE;

public class CheckPalindrome {

    static boolean checkPalindrome(char[] a) {

        if (a == null) {
            return false;
        }

        boolean found = true;

        int left = 0;
        int right = a.length - 1;

        while (left < right) {

            if (a[left] == a[right]) {
                left++;
                right--;
            }
            else {
                found = false;
                break;
            }
        }

        if (!found) {
            return false;
        }
        else {
            return true;
        }
    }

    public static void main(String[] args) {

        char[] a = {'m', 'a', 'd', 'a', 'm'};

        System.out.println(checkPalindrome(a));
    }
}

