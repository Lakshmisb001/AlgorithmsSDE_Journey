package LOOPS;

public class PrintingNumAndUsingBreak {
      public static void main(String[] args)
    {   /* 
        for(int i = 1; i <= 10 ; i++)
        { 
          if(i == 5)
            break; // 1,2,3,4  // stops at 5 ,5 will not print
          System.out.println(i);

        }
        */

     /*    for(char i = 'A'; i <= 'Z' ; i++)
        { 
          if(i == 'M')
            break; // 1,2,3,4  // stops at 5 ,5 will not print
          System.out.println(i);

        }
     */
   /*      long num = 12345697542L;
        for(int i = 0; i <= num ; i++)
        { 
          if(i == 7)
            break; 
          System.out.println(i);

        }
     */

  /*    for(int i = 1; i <= 20 ; i++)
        { 
          if(i % 2 != 0)  // printing even numbers
            continue; 
          System.out.println(i);

        }   */
     
  /*     for(int i = 1; i <= 20 ; i++)
        { 
          if(i % 2 == 0)  // printing odd. numbers
            continue; 
          System.out.println(i);

        }   
  */
      for(int i = 1 ; i<= 3 ; i++)
        {
          for(int j = 1 ; j <= 3; j++)
          {
            //System.out.print("* ");
            //System.out.print("A ");
            System.out.print(j);
          }
          System.out.println();
        }  
     

    }
}
