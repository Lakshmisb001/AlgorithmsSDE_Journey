package LOOPS;
import java.util.Scanner;
public class MultiplicationTable 
{
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num");
      int num = sc.nextInt();
      int i = 1;

 /*      for( i = 1 ; i <= 10 ;i++)
      { 
        int result  = num * i;
        System.out.println(num+ "*" + i + "=" + result);
      }
  */    
       
  /*     while(i<=10)
      {
        int result  = num * i;
        System.out.println(num+ "*" + i + "=" + result);
        i++;
      }
  */

      do{
        int result  = num * i;
        System.out.println(num+ "*" + i + "=" + result);
        i++;
      }while(i <= 10);

      sc.close();
    }
}
