//package CONDITIONAL.java;
import java.util.*;
public class login
 {
    public static void main(String[] args)
    {  
        
       String username = "Lakshmi";
       String password = "Lakshmi@2004";
       Scanner sc =  new Scanner(System.in);
       System.out.println("Enter your username");
       String user = sc.next();
       System.out.println("Enter your password");
       String pass = sc.next();
       if(username.equals(user)  && password.equals(pass))
       {
        System.out.println("login");
       }
       else
       {
        System.out.println("Invalid credentials");
       }

    }
}
