public class challenges
{
    public static void main(String[] args)
    {
        /* 
        int a = 10; //a=10;
        int b = 20; //b=20
        int c = a; //c=10;

        a = b; //a=20
        b = c; //b=10

       System.out.println(a);
       System.out.println(b);
       System.out.println(c);
       */ 
      /* 
       byte b = 126; // b=126
       System.out.println(b); //126
       b++; // b=127
       System.out.println(b); //127
       b++; // b=-128
       System.out.println(b); //128
       */
       byte b = Byte.MIN_VALUE;  // b = -128
       System.out.println(b); //-128
       b--; // b=127
       System.out.println(b); //127
       b--; // b=-126
       System.out.println(b); //126



    }
}
