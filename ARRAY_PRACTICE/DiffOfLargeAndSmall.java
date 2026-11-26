public class DiffOfLargeAndSmall {

    static int DiffernceOFLargestAndSmallest(int[] a)
    {
        int largest = a[0] ;
        int smallest = a[0]; // it works if we give smallest = lergest also
        
        for(int i = 0 ; i < a.length ; i++){
            if(a[i] > largest)
            {
                largest = a[i];
            }
            if(a[i] < smallest)
            {
                smallest = a[i];
            }
        }
            int Difference = largest - smallest;
            return Difference;  
    }
    public static void main(String[] args)
    {
        int[] a = {14, 3, 27, 9};
        System.out.println(DiffernceOFLargestAndSmallest(a));
    }
}
