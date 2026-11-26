package ALGORITHMS;

public class TwoPointerApproch {
     static void printFromLeftAndRightTowardsCenter(int[] numbers)
     {  
        System.out.println("print From Left And Right Towards Center");
        int Left = 0;
        int Right = numbers.length - 1;
        
        while(Left <= Right)
        {
          System.out.print(numbers[Left] + " -> " + numbers[Right] + " -> ");
          Left++;
          Right--;
        }
     }

    public static void main(String[] args)
    {
        int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        printFromLeftAndRightTowardsCenter(numbers);
    }
}
