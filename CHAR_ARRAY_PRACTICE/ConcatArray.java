package CHAR_ARRAY_PRACTICE;

public class ConcatArray {

    static char[] concatArray(char[] a1, char[] a2) {

        if (a1 == null || a2 == null) {
            return null;
        }

        int count = 0;
        int i = 0;

        while (i < a1.length) {
            count++;
            i++;
        }

        i = 0;
        while (i < a2.length) {
            count++;
            i++;
        }

        char[] result = new char[count + 1];
        int index = 0;

        i = 0;
        while (i < a1.length) {
            result[index] = a1[i];
            index++;
            i++;
        }

        result[index] = ' ';
        index++;

        i = 0;
        while (i < a2.length) {
            result[index] = a2[i];
            index++;
            i++;
        }

        return result;
    }

    public static void main(String[] args) {

        char[] a1 = {'r', 'a', 'm'};
        char[] a2 = {'k', 'u', 'm', 'a', 'r'};

        char[] result = concatArray(a1, a2);

        if (result != null) {
            for (int i = 0; i < result.length; i++) {
                System.out.print(result[i]);
            }
        }
    }
}
