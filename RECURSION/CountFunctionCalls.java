package RECURSION;

public class CountFunctionCalls {

    static int countFunctionCalls(int n)
    {
       int count = 0;
        if(n < 5)
        {   
            count = countFunctionCalls(n+1) ;
            count++;
            
            
        }
        return count;
    }
    public static void main(String[] args)
    {
        System.out.println(countFunctionCalls(1));
    }
}
