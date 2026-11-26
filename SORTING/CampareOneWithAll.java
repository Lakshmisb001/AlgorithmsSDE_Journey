public class CampareOneWithAll {

    static void campare(int[] arr)
    {
        
        for(int i = 0 ; i < arr.length ; i++)
        {
            for(int j = 0 ; j < arr.length ; j++)
            {
            if(arr[j] == arr[i])
            {
                continue;
            }
            else if (arr[j] > arr[i])
            {
                System.out.println(arr[j]+ ">" + arr[i]);
            }
            else 
            {
                 System.out.println(arr[j]+ "<" + arr[i]);
            }
        
           
        }
    }
    }
    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40};
        campare(arr);
    }
}
