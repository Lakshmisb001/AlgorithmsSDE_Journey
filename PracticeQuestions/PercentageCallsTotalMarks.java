import java.util.Scanner;

public class PercentageCallsTotalMarks {

    static int totalMarks(int a, int b, int c, int d, int e)
    {
        return a + b + c + d + e;
    }

    static int percentage(int a, int b, int c, int d, int e)
    {
        return totalMarks(a, b, c, d, e) * 100 / 500;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter five marks:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        System.out.println("Percentage = " + percentage(a, b, c, d, e) + "%");
    }
}