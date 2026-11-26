package RECURSION;

public class SumOfDigits {

    static int sumOfDigits(int n)
    {
        if (n <= 0)
        {
            return 0;
        }

        int digit = n % 10;
        n = n/10;
        return digit + sumOfDigits(n);
    }
     public static void main(String[] args)
    {
        System.out.println(sumOfDigits(136));
    }
}
