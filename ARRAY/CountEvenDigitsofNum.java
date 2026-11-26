public class CountEvenDigitsofNum {

    static int getCountOfEvenDigitsofNum(int[] nums)
    {
        if(nums == null || nums.length == 0)
        {
            return 0 ;
        }
        int count = 0;
        for(int  i = 0 ; i < nums.length ; i++)
        {
            int digitcount = 0;
            int n = nums[i];
            while(n != 0)
            {
            int digit = n % 10;
            // if(digit > 0)
            // {
              digitcount ++;
            // }
            n = n/10;
            }
         if(digitcount % 2 == 0)
         {
            count++;
         }
        }
        return count;
         
    }
    public static void main(String[] args)
    {
        int[] nums = {555,901,482,1771};
        System.out.println(getCountOfEvenDigitsofNum(nums));
    }
}
