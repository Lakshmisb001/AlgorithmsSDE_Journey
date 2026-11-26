package LOOPS;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        int Fact = 1;
        for(int i = 1;i <= num ; i++)  // Cannot invoke length() on the primitive type like int so given only i<= num directly
        {
             Fact = Fact * i;
        }    
        System.out.println(" Factorial of the " + num + " is " + Fact);
        sc.close();
    }
}
/* 
package LOOPS;

import java.util.Scanner;
import java.math.BigInte
public class Factorial {ger;


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int num = sc.nextInt();

        BigInteger Fact = BigInteger.ONE;

        for(int i = 1; i <= num; i++)
        {
            Fact = Fact.multiply(BigInteger.valueOf(i));
        }

        System.out.println("Factorial of the " + num + " is " + Fact);
    }
}

*/

