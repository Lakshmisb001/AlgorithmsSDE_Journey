package LOOPS;

public class PowerOfTwo 
{
    public static void main(String[] args)
    {  
   /*      int start = 1;
        int end = 64;
       for(start = 1 ; start <= end ; start = start*2)
       { 
         System.out.println(start);
       }
   */
     //while loop
      
   /*   int start = 1;
     int end = 64;
     while(start <= end)
     {
         System.out.println(start);
         start = start*2;
     }
    */     

     // do-while
     int start = 1;
     int end = 64;
     do{
      System.out.println(start);
      start = start*2;
     }while(start <= end);

    }
}
