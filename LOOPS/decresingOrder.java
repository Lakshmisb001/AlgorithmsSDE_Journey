package LOOPS;
public class decresingOrder
{
    public static void main(String[] args)
    {  
    /*    int start;
        int end = 60;
        for(start = 100; start >= 60; start = start-10 )
        {
            System.out.println(start);
        }
    */
     
       int start = 100;
       int end = 60;
       while(start >= end)
       {
        System.out.println(start);
        start = start-10 ;
       }
     

       //do-while
/*        int start = 100;
       int end = 60;
       do{
        System.out.println(start);
        start = start-10;
       }while(start >= end);
  */  
       
    }
}