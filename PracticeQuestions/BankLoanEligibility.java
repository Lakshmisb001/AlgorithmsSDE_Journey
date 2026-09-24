import java.util.Scanner;

public class BankLoanEligibility {
    void approve(int age , int salary)
    {
      if(age >= 21 && salary >= 30000)
        System.out.println("Loan Approved");
      else
        System.out.println(" Loan Not Approved");

    }
   public static void main(String[] args)
   {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter the age");
     int age  =  sc.nextInt();
     System.out.println("enter the salary");
     int salary  =  sc.nextInt();
    BankLoanEligibility O = new BankLoanEligibility();
    O.approve(age, salary);
       
    
   } 
}
