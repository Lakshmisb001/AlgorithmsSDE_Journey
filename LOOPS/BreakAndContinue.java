package LOOPS;

public class BreakAndContinue 
{
    public static void main(String[] args)
    {
        for(int i = 1; i <= 20 ; i++)
        { 
          if(i == 6)  // skipping 6
            continue; //
          if(i%2 != 0)  // printing only even and skipping the odd numbers
            continue;
          if(i == 15)
            break; // 1,2,3,4  // stops at 5 ,5 will not print
          System.out.println(i);

        }
    }
}
