public class session2
{
    public static void main(String[] args)
    {
        int Age = 24;

        int num1 = 6;
        int num2 = 79;

        int sum = num1 + num2;
        int sub = num2 - num1;

        System.out.println(Age);
        System.out.println(sum);
        System.out.println(sub);

        num1 = 5;
        num2 = 9;

        sum = num1 + num2;
        sub = num2 - num1;

        System.out.println(sum);
        System.out.println(sub);

        num2 = num1;  // copy of variable
        System.out.println(num2);

        int num3 = 10;
        int num4 = 100;

        System.out.println(num4);

        num4 = num3;
        num4 = 30;  // update of variable

        System.out.println(num4);

        // Swapping
        System.out.println("Before swapping");

        System.out.println("num3 = " + num3);
        System.out.println("num4 = " + num4);

        int temp = num3;
        num3 = num4;
        num4 = temp;

        System.out.println();

        System.out.println("After swapping");

        System.out.println("num3 = " + num3);
        System.out.println("num4 = " + num4);

        // Type casting
        float num5 = 10.1f;

        System.out.println("Before type casting: " + num5);

        int num6 = (int) num5;

        System.out.println("After type casting: " + num6);
    }
}