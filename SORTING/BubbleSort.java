public class BubbleSort
{
   static void bubbleSort(int[] array)
   {
     if(array == null || array.length == 0 || array.length == 1)
     return;


    for(int i = 0; i < array.length; i++)
    {
        for(int j = 0; j < array.length - 1; j++)
        {
            if(array[j] > array[j + 1])
            {
                int temp = array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
            }
        }
    }
}

static void PrintArray(int[] array)
{
    if(array == null)
    {
        System.out.println("Array is null");
        return;
    }

    if(array.length == 0)
    {
        System.out.println("Array is empty");
        return;
    }

    if(array.length == 1)
    {
        System.out.println("Array has only one element: " + array[0]);
        return;
    }

    for(int value : array)
    {
        System.out.print(value + ",");
    }
    System.out.println();
}

public static void main(String[] args)
{
    // int[] array = {5, 4, 3, 2, 1};
    // int[] array = {54, 19, 3, 2};
    // int[] array = {10};
    int[] array = null;
    // int[] array = {};
    // int[] array = {-5, -4, -19, 2, 3};

    System.out.println("Before Sorting");
    PrintArray(array);

    bubbleSort(array);

    System.out.println("After Sorting");
    PrintArray(array);
}


}
