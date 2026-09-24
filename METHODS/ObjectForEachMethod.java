package METHODS;

public class ObjectForEachMethod {
      // 1 - No aruguments , No return 
     void greet()
    {
        System.out.println("hi");
    }

 // 2 - Arguments,no return
     void printSum( int a, int b)
    {
         System.out.println("Sum = "+(a+b));
    }

 // 3 - No arguments but return
    int getNumber()
   {
     return 100;
   }   

 // 4 - arguments and return
     int max( int x , int y)
    {
        if(x > y)
        
          return x;
        
        else
          return y; 
    }
        
    public static void main(String[] args)
    {
      // object 1 for greet
       ObjectForEachMethod obj1 = new ObjectForEachMethod();
       obj1.greet();

      //object 2 for printSum
       ObjectForEachMethod obj2 = new ObjectForEachMethod();
       obj2.printSum(10,20);

      //3 object 3 for getNumber
      ObjectForEachMethod obj3 = new ObjectForEachMethod();
      int num = obj3.getNumber();
      System.out.println(num);  // 100

      //4 object 4 for max
      ObjectForEachMethod obj4 = new ObjectForEachMethod();
      int largest = obj4.max(25,40);
      System.out.println(largest);

    }
}
