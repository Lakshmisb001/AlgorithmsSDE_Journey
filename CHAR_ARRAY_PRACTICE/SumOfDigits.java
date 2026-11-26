package CHAR_ARRAY_PRACTICE;


public class SumOfDigits {

    static int sumOfDigits(char[] a) {

        int sum = 0;

        if (a == null) {
            return 0;
        }

        for (int i = 0; i < a.length; i++) {

            // Check whether the character is a digit
            if (a[i] >= '0' && a[i] <= '9') {

                // Convert the digit character into an integer
                sum = sum + (a[i] - '0');
            }
        }

        return sum;
    }

    public static void main(String[] args) {

        char[] a = {'a', '8', 'b', '4', '2'};

        System.out.println(sumOfDigits(a));
    }
}

