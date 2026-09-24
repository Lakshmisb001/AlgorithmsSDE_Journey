package METHODS;

public class WaysOfMethods
{
 // 1 - No aruguments , No return 
    static void greet()
    {
        System.out.println("hi");
    }

 // 2 - Arguments,no return
    static void printSum( int a, int b)
    {
         System.out.println("Sum = "+(a+b));
    }

 // 3 - No arguments but return
   static int getNumber()
   {
     return 100;
   }   

 // 4 - arguments and return
    static int max( int x , int y)
    {
        if(x > y)
        
          return x;
        
        else
          return y; 
    }
        
    public static void main(String[] args)
    {
      //1
      greet();

      //2
      printSum(10,20);

      //3
      int num = getNumber();
      System.out.println(num);  // 100

      //4
      int largest = max(25,40);
      System.out.println(largest);

    }
}
