package LOOPS;

public class whileInsidewhile {
    public static void main(String[] args)
    {
        int i = 1;

        while(i <= 3)
        {
          int j = 1;

          while(j <= 4)
          {

           // System.out.print("* ");
              System.out.print( j+" ");
            j++;
          }
            System.out.println();
            i++;

        }
    }
}
