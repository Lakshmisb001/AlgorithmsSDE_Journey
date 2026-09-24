package METHODS;

public class Example {
    
    
    int getSum(int a , int b)
        {
            return a+b;
        }
    
    public static void main(String[] args)
    {
        int a = 10 ;
        int b = 20 ; 
        Example O = new Example();
        Example B = new Example();
        int Sum = O.getSum(a,b);
        int add = B.getSum(a,b);
        System.out.println(Sum);
        System.out.println(add);
        
    }
}


