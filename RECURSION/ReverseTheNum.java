package RECURSION;

public class ReverseTheNum {

    static int reverse = 0;
    static int reversetheNum(int n)
    {
        if(n <= 0)
        {
            return reverse;
        }
        int digit = n%10;
        reverse = digit + (reverse * 10);
        n = n/10;
        return reversetheNum(n);
    }
    public static void main(String[] args)
    {
        System.out.println(reversetheNum(136));
    }
}
