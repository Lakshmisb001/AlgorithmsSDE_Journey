//package OPERATORS;

public class Operators 
{
    public static void main(String[] args)
    {
        int a = 20;
        int b = 30;

        System.out.println(a);
        System.out.println(a);

        System.out.println();

        //Arithmetic operators
        System.out.println("Addition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("Multiplication:"+(a*b));
        System.out.println("Division:"+(a/b));
        System.out.println("Modulus:"+(a%b));
         
        //Unary operations
        System.out.println("Increment:"+(a++));
        System.out.println("Decrement:"+(a--));
        System.out.println("PreIncrement:"+(++a));
        System.out.println("PreDecrement:"+(--a));

        //Integer vs Float
        int i = 10;
        float f = 23f;
        System.out.println("Addition of Integer and Float:"+(i +f));
        System.out.println("Subtraction of Integer and Float:"+(i-f));
        System.out.println("Multiplication of Integer and Float:"+(i*f));
        System.out.println("Division of Integer and Float:"+(i/f));
        System.out.println("Modulus of Integer and Float:"+(i%f));


        //Precendece of operators


        //Boolean operators
        boolean x = true;
        boolean y = false;
        System.out.println("addition boolean:"+(x && y));
        System.out.println("subtaction boolean:"+(x || y));
        System.out.println("multiplication boolean:"+(x ^ y));
       // System.out.println("Div boolean:"+(x/y));
       // System.out.println("Modulus boolean:"+(x%y));



    }
}
