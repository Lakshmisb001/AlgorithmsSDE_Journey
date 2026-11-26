package RECURSION;

public class PrintNtoOne {

    static void printNtoOne(int i)
    {
        if(i > 0)
        {
          System.out.println(i);
          printNtoOne(i - 1);
        }
    }

    public static void main(String[] args)
    {
         printNtoOne(5);
    }
}
