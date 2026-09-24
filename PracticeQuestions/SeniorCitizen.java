import java.util.*;
public class SeniorCitizen{
    boolean citizen(int age)
    {
       if(age > 60)
       {
        return true;
       }
       else{
        return false;
       }
    }
    public static void main(String[] args)
    {  Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
       int age  =  sc.nextInt();
        SeniorCitizen O = new SeniorCitizen();
        boolean result = O.citizen(age);

        System.out.println(result);

        if(result)
        {
            System.out.println("Senior citizen");
        }
        else
        {
            System.out.println("Not Senior citizen");
        }
    }
}