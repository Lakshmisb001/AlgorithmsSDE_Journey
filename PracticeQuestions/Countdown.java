import java.util.*;
public class Countdown {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the countDown");
        int countDown = sc.nextInt();
        for(int i = countDown ; i > 0 ; i -- )
        {
            System.out.print(i + " ");
        }
    }
}
