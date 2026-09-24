package METHODS;

public class AddNumbers
{
    // static void add(int a,int b)
    // {
    //     int c = a+b;
    //     System.out.println(c);
    // }
    // public static void main(String[] args)
    // {
    //   add(10,50);
    // }


     int add(int a,int b)

    {  
       return a+b;
    }
    public static void main(String[] args)
    {
      AddNumbers c = new AddNumbers();
      int num = c.add(10,50);
      System.out.println(num);
    }
}
