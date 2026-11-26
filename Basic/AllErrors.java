public class AllErrors
{
    public static void main(String[] args)
    {
        // =====================================================
        // 1. SYNTAX ERROR
        // =====================================================

        int a = 10;   // FIX: Added missing semicolon ;

        System.out.println(a);   // FIX: Added missing semicolon ;


        // =====================================================
        // 2. SEMANTIC / LOGICAL ERROR
        // =====================================================

        int age = 20;

        if (age >= 18)   // FIX: Changed < to >=
        {
            System.out.println("Eligible to vote");
        }

        // ERROR:
        // if (age < 18)
        // This condition was logically wrong.
        // For voting, age should be 18 or above.


        // =====================================================
        // 3. TYPE MISMATCH ERROR
        // =====================================================

        double number = 10.5;   // FIX: Changed int to double

        System.out.println(number);

        // ERROR:
        // int number = 10.5;
        //
        // 10.5 is a double.
        // Therefore, it cannot be directly stored in int.


        // =====================================================
        // 4. WRONG METHOD ERROR
        // =====================================================

        String name = "Lakshmi";

        System.out.println(name);   // FIX: Used correct method

        // ERROR:
        // name.print();
        //
        // String does not have a print() method.
        // System.out.println() is used to print the value.


        // =====================================================
        // 5. RETURN TYPE MISMATCH ERROR
        // =====================================================

        double result = getValue();   // FIX: Changed int to double

        System.out.println(result);

        // ERROR:
        // int result = getValue();
        //
        // getValue() returns double.
        // Therefore, result must also be double.


        // =====================================================
        // 6. DUPLICATE VARIABLE ERROR
        // =====================================================

        int number1 = 10;

        int number2 = 20;   // FIX: Used a different variable name

        System.out.println(number1);
        System.out.println(number2);

        // ERROR:
        // int number = 10;
        // int number = 20;
        //
        // The same variable cannot be declared twice
        // inside the same scope.


        // =====================================================
        // 7. LOCAL VARIABLE ERROR
        // =====================================================

        int x = 100;   // FIX: Initialized the local variable

        System.out.println(x);

        // ERROR:
        // int x;
        // System.out.println(x);
        //
        // Local variables must be initialized
        // before they are used.


        // =====================================================
        // 8. CURLY BRACE ERROR
        // =====================================================

        if (age >= 18)
        {
            System.out.println("Adult");
        }   // FIX: Added the missing closing curly brace }


        // =====================================================
        // 9. CASE-SENSITIVE ERROR
        // =====================================================

        int marks = 90;

        System.out.println(marks);   // FIX: Used correct lowercase name

        // ERROR:
        // System.out.println(Marks);
        //
        // Java is case-sensitive.
        // marks and Marks are two different names.


        // =====================================================
        // FINAL OUTPUT
        // =====================================================

        System.out.println("All errors fixed!");
    }


    // =========================================================
    // METHOD FOR RETURN TYPE MISMATCH EXAMPLE
    // =========================================================

    public static double getValue()
    {
        return 10.5;   // FIX: Return value matches double
    }
}