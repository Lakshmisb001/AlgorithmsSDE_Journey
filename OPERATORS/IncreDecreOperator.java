//package OPERATORS;

public class IncreDecreOperator {
    public static void main(String[] args){
        int count = 10;
        System.out.println(count++); //10  ,10 count = count + 1
        System.out.println(count); //11
        System.out.println(count++); //11
        System.out.println(count++); //12
        System.out.println(count); //13

        //Decrement

        System.out.println(count--); // 13
        System.out.println(count); //12
        System.out.println(count--); //12
        System.out.println(count--); //11
       

        System.out.println(++count); //11
        System.out.println(count); //11
        System.out.println(++count); //12
        System.out.println(++count); //13

        System.out.println(--count); //12
        System.out.println(count); //12
        System.out.println(--count); //11
        System.out.println(count); //11


        System.out.println("Assignment");
        int store = count;
        store++;
        System.out.println(store); // 12
      
        int count1 = 12;
        int count2 = count1++;
        System.out.println(count2); //12
        System.out.println(count1); //13

        int a = 13;
        int b = ++a;
        System.out.println(b); // 14
        System.out.println(a); //14
        
        //Behaviour in expression

        System.out.println("Behaviour in expression");
        int c = 10;
        System.out.println(c++ + 5); //10+5=15
        System.out.println(c); //11
        System.out.println(++c + 5); //12+5 = 17
        System.out.println(c); // 12


      //confusing Behaviour in expression
        System.out.println("confusing Behaviour in expression");
        int num = 10;
        System.out.println(num++ + ++num); // 10 + 12 = 22
        
        int num1 = 11;
        System.out.println(num1++ + num1++);  // 11 +  12 = 23
       
        //sub
        int num2 = 12;
        System.out.println(num2++ - ++num2); // 12 - 14 = -2

        int num3 = 20;
        System.out.println(++num3 + --num3); // 21 + 20 = 41

       int x=5;
       int y=10;
       System.out.println(x++  + ++y); // 5 + 11 = 15
       System.out.println(x); // 6
       System.out.println(y); // 11

       int z = 4;
       System.out.println(++z + z++); // 5 + 5 = 10
       System.out.println(z); // 6

    }

}
