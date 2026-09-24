import java.util.Scanner;

public class UserLoginSystem {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String Username = "admin";
        String Password = "java123";

        boolean success = false;

        for(int attempt = 1; attempt <= 3; attempt++)
        {
            System.out.println("Enter Username:");
            String username = sc.next();

            System.out.println("Enter Password:");
            String password = sc.next();

            if(Username.equals(username) && Password.equals(password))
            {
                System.out.println("Success");
                success = true;
                break;
            }
            else
            {
                System.out.println("Invalid Username or Password");
            }
        }

        if(success == false)
        {
            System.out.println("Locked");
        }
    }
}