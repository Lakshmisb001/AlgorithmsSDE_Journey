package METHODS;

public class MethodNonVoid
 { 
    static int max(int x ,int y) // x = 10,y = 15 -- recieved data -- formal parameter
    {
        if(x > y)
        
          return x;
        
        else
          return y;   // return 15
        
        // scope checking

        // System.out.println(a); // error-cannot be resolved to variable
        // because a is not in this method
       
            
    }
    public static void main(String[] args)
    {
      int a = 10; // a = 10,b = 15 -- parameter passing --send data -- actual parameter
      int b = 15;
      int c = max(a,b);
      System.out.println(c);

      // scope checking

      // System.out.println(x); // error because - x ix not in this method

    }
}
