//package ARRAY;

public class VariableArgumentsDemo {

    static void show(int number ,String...names)
    {
        System.out.println(number);

        for (String name : names)
       {
        System.out.println(name);
      }
      System.out.println();
    }
    public static void main(String[] args)
    {
        show(10);
        show(10,"Ram");
        show(10,"Ram" , "Shyam");
    }
}
