public class MergeSort {

    // merge function
    public static void merge(int[] A , int low ,int mid , int high)
    {
        int temp[] = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        //campare

        while(i <= mid && j <= high)
        {
            if(A[i] <= A[j])
            {
                temp[k] = A[i];
                i++;
            }
            else
            {
                temp[k] = A[j];
                j++;
            }
         k++;   
        }

        //copy remaining elements
         while(i <= mid)
        {
           temp[k] = A[i];
           i++;
           k++;  
        }

         while(j <= high)
        {
           temp[k] = A[j];
           j++;
           k++;  
        }

        // copy back to original array

        for(i = low , k = 0; i <= high ; i++ , k++)
        {
            A[i] = temp[k];
        }
    }

    static void mergesort(int[] A , int low , int high)
    {
        if(low >= high)
        {
            return;
        }
        int mid = low + (high-low)/2;

        mergesort(A , low , mid);
        mergesort(A , mid+1, high);
        merge(A , low , mid , high);

    }

    static void printArray(int[] A)
    {
        for(int i = 0 ; i < A.length ; i++)
        {
            System.out.print(A[i] + " ");
        }
    }
    public static void main(String[] args)
    {
        int[] A = {10, 4, 8, 5, 6, 3, 7, 2, 1, 9};

        System.out.println("Before Sorting");
        printArray(A);
        System.out.println();

        mergesort(A, 0, A.length-1);

        System.out.println("After Sorting");
        printArray(A);


    }
}
