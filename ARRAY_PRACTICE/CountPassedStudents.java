public class CountPassedStudents {

// Question:
// Given marks of a class, return how many students passed.
// Pass mark is 35.
//
// Input:  [40, 22, 35, 90, 18]
// Output: 3
//
// A student passes if marks are greater than or equal to 35.

static int countPassed(int[] marks) {

    int count = 0;

    if(marks == null ){
        return 0;
    }

    for (int i = 0; i < marks.length; i++) {
        if (marks[i] >= 35) {
            count++;
        }
    }

    return count;
}

public static void main(String[] args) {
   // int[] marks = null;
    int[] marks = {40, 22, 35, 90, 18};

    System.out.println(countPassed(marks));
}


}
