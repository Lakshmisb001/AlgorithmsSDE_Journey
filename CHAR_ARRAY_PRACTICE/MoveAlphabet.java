package CHAR_ARRAY_PRACTICE;

public class MoveAlphabet {

    static char[] moveAlphabet(char[] a) {
        if (a == null) {
            return null;
        }

        for (int i = 0; i < a.length; i++) {
            int value = (int) a[i];

            if ((value >= 65 && value <= 90) ||
                (value >= 97 && value <= 122)) {

                if (value == 90) {
                    a[i] = (char) 65;
                } else if (value == 122) {
                    a[i] = (char) 97;
                } else {
                    a[i] = (char) (value + 1);
                }
            }
        }

        return a;
    }

    public static void main(String[] args) {
        char[] a = {'a', 'z', 'B', 'Z', '1'};
        char[] result = moveAlphabet(a);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

//without ASCII


// public class MoveAlphabet {

//     static char[] moveAlphabet(char[] a) {

//         if (a == null) {
//             return null;
//         }

//         for (int i = 0; i < a.length; i++) {

//             // Check uppercase OR lowercase letters
//             if ((a[i] >= 'A' && a[i] <= 'Z') ||
//                 (a[i] >= 'a' && a[i] <= 'z')) {

//                 if (a[i] == 'Z') {
//                     a[i] = 'A';  // Z becomes A
//                 }
//                 else if (a[i] == 'z') {
//                     a[i] = 'a';  // z becomes a
//                 }
//                 else {
//                     a[i] = (char) (a[i] + 1);
//                 }
//             }
//         }

//         return a;
//     }

//     public static void main(String[] args) {

//         char[] a = {'a', 'z', 'B', 'Z', '1'};

//         char[] result = moveAlphabet(a);

//         for (int i = 0; i < result.length; i++) {
//             System.out.print(result[i] + " ");
//         }
//     }
// }