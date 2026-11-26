public class defalutvalues {

    // Static variable
    static int a;

    public static void main(String[] args)
    {
        // Static variable gets default value
        System.out.println("Static a = " + a);

        // Local variable
        int b;

        // System.out.println("Local b = " + b);
        // ERROR: b has not been initialized

        b = 10;

        System.out.println("Local b = " + b);
    }
}

