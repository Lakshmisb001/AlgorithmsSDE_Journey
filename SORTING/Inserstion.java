public class Inserstion {

    static int[] inserstion(int[] arr)
    {
        for(int j = 1 ; j < arr.length ; j++)
        {
            int i = j -1;

            int key = arr[j];
            while(i >= 0)
            {
              if(key < arr[i])
              {
                  arr[i + 1 ] = arr[i];
                  i--;
              }
            }
             arr[i + 1] = key;
        }
        return arr;
    }
    public static void main(String[] args)
    {
        int[] arr = { 8 , 7 , 6 , 5 ,4};
        int[]  result = inserstion(arr);
        for(int i = 0 ; i < result.length ; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
}
