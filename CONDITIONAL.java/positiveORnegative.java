//package CONDITIONAL.java;
import java.util.*;
public class positiveORnegative
{
    public static void main(String[] args)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter num");
    int num = sc.nextInt();
    if(num > 0 )
    {
    System.out.println("postive");
    }
    else if(num < 0)
    {
        System.out.println("negative");
    }
    else
    {
        System.out.println("null"); // because user enter zero ,zero is null
    }
}
}