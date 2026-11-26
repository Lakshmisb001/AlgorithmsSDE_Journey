public class Test
{
    int a;          // instance variable

    public static void main(String[] args)
    {
        Test obj = new Test();

        System.out.println(obj.a);
    }
}


/* 
Test class
   ↓
creates
   ↓
obj (object)
   ↓
has
   ↓
a = 0

*/