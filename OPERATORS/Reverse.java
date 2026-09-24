//package OPERATORS;
public class Reverse
{
    public static void main(String[] args)
    {
      int num = 527;
      int reverse = num%10;
      num = num/10;
      //System.out.println(num);
      
      reverse = reverse*10 + num % 10;
      num = num/10;
      reverse = reverse*10 + num % 10;
      System.out.println(reverse);
    }
}