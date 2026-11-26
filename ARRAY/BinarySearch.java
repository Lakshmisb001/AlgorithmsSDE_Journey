public class BinarySearch {
    
    public static int binarySearch(int[] array, int target)
    {
        // Edge case 1: Array is null
        if (array == null)
        {
            return -1;
        }

        // Edge case 2: Empty array
        if (array.length == 0)
        {
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = array.length - 1;

        while (leftIndex <= rightIndex)
        {
            int mid = leftIndex + (rightIndex - leftIndex) / 2;

            if (array[mid] == target)
            {
                return mid;
            }
            else if (array[mid] > target)
            {
                rightIndex = mid - 1;
            }
            else
            {
                leftIndex = mid + 1;
            }
        }
         return -1;
    }

    public static void main(String[] args)
    {
        int[] array = {10, 20, 30, 40, 50, 60, 70};
        int target = 60;
        int result = binarySearch(array, target);
        System.out.println("Target found at index: " + result);
    }
}

