package LOOPS;

public class Max {

     int findMax(int[] arr)
    {
        int max = arr[0];
        for(int x : arr)
        {
            if(x > max)
            {
                max = x;
            }
        }
        return max;
    }
    public static void main(String[] args)
    {
        Max obj = new Max();
        int[] arr = {10, 20, 5, 7};
        System.out.println(obj.findMax(arr));

    }
}
