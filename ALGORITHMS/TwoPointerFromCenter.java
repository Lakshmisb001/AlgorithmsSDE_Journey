package ALGORITHMS;
class TwoPointerFromCenter 
{
    static void printFromCenterToLeftAndRight(int[] numbers) 
    {
        int length = numbers.length;

        int leftIndex=0;
        int rightIndex= length - 1;

        // Even length
        if(length % 2 == 0) 
        {
            
            rightIndex = length / 2;
            leftIndex = rightIndex- 1 ;  // it means length/2 - 1
        }
        // Odd length
        else
        {
            leftIndex = length / 2;
            rightIndex = leftIndex ;  //leftIndex means length / 2;
        }

        while(leftIndex >= 0 && rightIndex <= length-1)
        {  if(leftIndex == rightIndex)
           {
              System.out.print(numbers[leftIndex]);
              
           }
           else{
            System.out.print(numbers[leftIndex] + " -> " + numbers[rightIndex] + " -> ");
            leftIndex--;
            rightIndex++;
           }
           
        }
    }

    public static void main(String[] args)
    {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9 ,10};

        printFromCenterToLeftAndRight(numbers);
    }
}