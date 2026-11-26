
public class OverWithMostRuns {

    static int overWithMostRuns(int[] a) {

        int overNumber = 0;
        int mostRuns = a[0];

        for (int i = 0; i < a.length; i++) {

            if (a[i] > mostRuns) {
                mostRuns = a[i];
                overNumber = i;
            }
        }

        // Add 1 because over numbers start from 1
        return overNumber + 1;
    }

    public static void main(String[] args) {

        int[] a = {6, 12, 4, 15, 9};

        System.out.println(overWithMostRuns(a));
    }
}
