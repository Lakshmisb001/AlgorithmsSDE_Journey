package RECURSION;

public  class CalculatePowerOfNum {

    static int count = 0;
    static int powerOfNum(int n)
    {
         count++;
         if(count > 5)
         {
            return 1;
         }
         return 2 * powerOfNum(2);
    }
    public static void main(String[] args)
    {
          System.out.println(powerOfNum(2));
    }
}
