import java.util.Scanner;

public class IncomeTaxSlab {

    void tax(int income)
    {
        if(income <= 250000)
        {
            System.out.println("No Tax");
        }
        else if(income <= 500000)
        {
            System.out.println("10% Tax");
        }
        else if(income <= 1000000)
        {
            System.out.println("20% Tax");
        }
        else
        {
            System.out.println("30% Tax");
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter annual income");
        int income = sc.nextInt();

        IncomeTaxSlab O = new IncomeTaxSlab();

        O.tax(income);
    }
}