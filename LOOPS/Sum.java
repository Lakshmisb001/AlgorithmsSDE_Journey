package LOOPS;

public class Sum {
     int findSum(int[] arr)
    {
        int sum = 0;

        for(int x : arr)
        {
            sum = sum + x;
        }
        return sum;
    }
    public static void main(String[] args)
    {   
        Sum obj = new Sum();
        int[] arr = {1,3,5,7};
        System.out.println(obj.findSum(arr));
    }
}

