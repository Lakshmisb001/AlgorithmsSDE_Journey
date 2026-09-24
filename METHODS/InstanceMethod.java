package METHODS;

public class InstanceMethod
 {  
     // demo  of instance method (create object and access)

     int max(int x , int y)
     {
        if(x > y)
        
          return x;
        
        else
          return y;   // return 15
     }

    public static void main(String[] args)
    {
      int a = 10 , b = 15;
      InstanceMethod m = new InstanceMethod();
      int c = m.max(a,b);
      System.out.println(c);
    }
}
