import java.util.Scanner;

public class LargestCallsMax {

    static int max(int a, int b)
    {
        if(a > b)
            return a;
        else
            return b;
    }

    static int largest(int a, int b, int c)
    {
        int first = max(a, b);      // max() call 1
        int result = max(first, c); // max() call 2

        return result;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println("Largest = " + largest(a, b, c));
    }
}