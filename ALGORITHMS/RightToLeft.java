package ALGORITHMS;

public class RightToLeft {

    static  void  PrintArrayRightToLeft(int[] numbers)
    {
      System.out.println("Algorithm 1 right to left printing elements");

      for(int i = numbers.length-1 ; i >= 0  ; i--)
      {
        System.out.print(numbers[i]);
          if( i != 0)
          {
            System.out.print(" -> ");
          }

      }
        
    }
    public static void main(String[] args)
    {
        int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
       PrintArrayRightToLeft(numbers);
         
         
    }
}
