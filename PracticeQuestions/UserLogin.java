import java.util.Scanner;
public class UserLogin {
     void login(String username, String Password)
    {
      if("Lakshmi".equals(username) && "Lakshmi@2004".equals(Password) )
        System.out.println("Login succesful");
      else
        System.out.println(" login failed");

    }
   public static void main(String[] args)
   {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter the username");
     String username  =  sc.next();
     System.out.println("enter the Password");
     String Password  =  sc.next();
     UserLogin O = new UserLogin();
     O.login(username, Password);
       
    
   } 
}


