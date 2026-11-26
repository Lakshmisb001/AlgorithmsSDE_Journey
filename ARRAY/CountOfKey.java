//package ARRAY;

public class CountOfKey {

    static int Count(int key ,int...arr)
    {   
        int count = 0;
        for(int x : arr)
        {
            if(x == key)
            {
                count++;
            }
        }
       return count;
    }
    public static void main(String[] args)
    {   int[]  arr = {10,20,30,20,40,20};
        System.out.println(Count (20,arr) );
    }
}
