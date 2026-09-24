//package OPERATORS;

public class SumOfDigits
 {
    public static void main(String[] args)
    {
        int num = 482;
        int rem1 = num%10;
        num = num/10;
        int rem2 = num%10;
        num = num/10;
        int result = rem1+rem2+num;
        System.out.println(result);
    }
}
