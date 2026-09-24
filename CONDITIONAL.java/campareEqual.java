//package CONDITIONAL.java;

public class campareEqual 
{
    public static void main(String[] args)
    {
      System.out.println("Scenario 1 :Both string Literals");
      String s1 = "Java";
      String s2 = "Java";

      System.out.println(s1 == s2);  // true
      System.out.println(s1.equals(s2)); // true

      System.out.println("Scenario 2 :Both using new");
      String s3 =  new String("Java");
      String s4 = new String("Java");

      System.out.println(s3 == s4); //false
      System.out.println(s3.equals(s4)); //true

      System.out.println("Scenario 3 :Literal vs new");
      String s5 =  "Java";   // here both have differnt address
      String s6 = new String("Java");
      //String s6 =  "Java"; 

      System.out.println(s5 == s6); //false
      System.out.println(s5.equals(s6)); //true
      
      // it just to woth differnt literals 
      System.out.println("Scenario 4 :both literals");
      String s7 =  "Java";
      String s8 = "Python";

      System.out.println(s7 == s8); // false
      System.out.println(s7.equals(s8)); //false








    }
}
