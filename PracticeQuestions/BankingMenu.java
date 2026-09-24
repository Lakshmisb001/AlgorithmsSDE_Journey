import java.util.Scanner;

public class BankingMenu {

    static void checkBalance()
    {
        System.out.println("Balance Checked");
    }

    static void deposit()
    {
        System.out.println("Deposit Selected");
    }

    static void withdraw()
    {
        System.out.println("Withdraw Selected");
    }

    public static void main(String[] args)
    {
        System.out.println("PROGRAM STARTED");
        Scanner sc = new Scanner(System.in);

        int choice;

        do
        {
            System.out.println(" BANKING MENU ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("Enter your choice:");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    System.out.println("Exited");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);
    }
}