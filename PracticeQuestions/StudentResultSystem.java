import java.util.Scanner;

public class StudentResultSystem {

    static int totalMarks(int a, int b, int c, int d, int e)
    {
        return a + b + c + d + e;
    }

    static int percentage(int total)
    {
        return total * 100 / 500;
    }

    static char grade(int percentage)
    {
        if(percentage >= 90)
            return 'A';
        else if(percentage >= 80)
            return 'B';
        else if(percentage >= 70)
            return 'C';
        else if(percentage >= 60)
            return 'D';
        else
            return 'F';
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter five marks:");

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        int total = totalMarks(m1, m2, m3, m4, m5);
        int percent = percentage(total);
        char g = grade(percent);

        System.out.println("Result Card ");
        System.out.println("Name       = " + name);
        System.out.println("Total      = " + total + " / 500");
        System.out.println("Percentage = " + percent + "%");
        System.out.println("Grade      = " + g);
    }
}