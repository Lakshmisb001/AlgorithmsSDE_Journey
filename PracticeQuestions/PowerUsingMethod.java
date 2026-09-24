import java.util.Scanner;

public class PowerUsingMethod {

    static int power(int base, int exponent)
    {
        int result = 1;

        for(int i = 1; i <= exponent; i++)
        {
            result = result * base;
        }

        return result;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter base:");
        int base = sc.nextInt();

        System.out.println("Enter exponent:");
        int exponent = sc.nextInt();

        System.out.println(power(base, exponent));
    }
}