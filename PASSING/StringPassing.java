package PASSING;

public class StringPassing 
{
     static void welcome(String name1)
     {
        System.out.println("Welcome " + name1);
     }


    public static void main(String[] args)
    {
        String name = "Lakshmi";
        welcome(name); // it is carrying address to method now not name

    }
}
