import java.util.Scanner;

public class AreaOfSquare {

    static int square(int length)
    {
        return length * length;
    }

    static int areaOfSquare(int length)
    {
        return square(length);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the side:");
        int length = sc.nextInt();

        System.out.println("Area of Square = " + areaOfSquare(length));
    }
}