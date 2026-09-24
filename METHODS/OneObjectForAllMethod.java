package METHODS;

public class OneObjectForAllMethod {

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
       ObjectForEachMethod obj1 = new ObjectForEachMethod();  // creting one object for all methods

       obj1.greet();  

       obj1.printSum(10,20); 

       int num = obj1.getNumber();
       System.out.println(num);  // 100

       int largest = obj1.max(25,40);
       System.out.println(largest);

             

    }
}


