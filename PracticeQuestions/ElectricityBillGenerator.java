import java.util.Scanner;

public class ElectricityBillGenerator {

    static int calculateBill(int units)
    {
        int bill;

         if(units <= 100)
        {
            bill = units * 10;
        }
        else if(units <= 20)
        {
            bill = units * 20;
        }
        else if(units <= 300)
        {
            bill = units * 30;
        }
        else
        {
            bill = units * 50;
        }

        return bill;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter units:");
        int units = sc.nextInt();

        System.out.println("Bill Amount =  " + calculateBill(units));
    }
}