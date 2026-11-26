//package ARRAY;

public class VariableArguments {

    static void show(int...a)
    {
        System.out.println("Arguments");
        for(int i = 0 ; i < a.length ; i++)
        {
           System.out.print(a[i]);

            if( i != a.length-1)
          {
            System.out.print(",");
          }
          System.out.println();

        }
       
    }
    /* 
    static void show()
    {
        System.out.println("No arg");
    }

    static void show(int a)
    {
        System.out.println("one arg");
    }

    static void show(int a , int b)
    {
        System.out.println("two arg");
    }
    */
    public static void main(String[]  args)
    {
      show();
      show(15);
      show(15,16);
      show(15,16,17,18,19); // but it internally happening as  show(new int[] {15,16,17,18,19})
    }
}
