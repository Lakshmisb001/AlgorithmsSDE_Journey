import java.util.*;

public class StudentPassFail {

    boolean result(int marks)
    {
        if(marks >= 35)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks:");
        int marks = sc.nextInt();

        StudentPassFail O = new StudentPassFail();

        if(O.result(marks))
        {
            System.out.println("Pass");
        }
        else
        {
            System.out.println("Fail");
        }
    }
}