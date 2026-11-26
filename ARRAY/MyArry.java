public class MyArry
{
    int length;          // total size of the array
    int rightIndex;      // pointing at empty box
    int[] array;

    public MyArry()
    {
        length = 5;
        array = new int[length];       // [0][0][0][0][0] -> initial array
        rightIndex = 0;
    }

    // Insert at end
    public void insertAtEnd(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }

        array[rightIndex] = value;
        rightIndex++;
    }

    // Insert at start
    public void insertAtStart(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is Full");
            return;
        }
        else
        {
            // shift element one position to right
            for(int i = rightIndex - 1; i >= 0; i--)
            {
                array[i + 1] = array[i];
            }

            // insert
            array[0] = value;
            rightIndex++;
        }
    }

    // Insert at any position
    public void InsertAtAnyPosition(int position, int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array Is Full");
            return;
        }

        if(position < 0 || position > rightIndex)
        {
            System.out.println("Invalid Position");
            return;
        }

        // shift elements one position to right
        for(int i = rightIndex - 1; i >= position; i--)
        {
            array[i + 1] = array[i];
        }

        array[position] = value;
        rightIndex++;
    }

    // ===================== Deletion =====================

    // Delete from end
    public void deleteFromEnd()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array Is Empty");
            return;
        }

        array[rightIndex - 1] = 0;
        rightIndex--;
    }

    // Delete from start
    public void deleteFromStart()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }

        // shift elements from index = 0 (from start)
        for(int i = 0; i < rightIndex - 1; i++)
        {
            array[i] = array[i + 1];
        }

        rightIndex--;
        array[rightIndex] = 0;
    }

    // Delete from any position
    public void deleteFromAnyPosition(int position)
    {
        if(rightIndex == 0)
        {
            System.out.println("Empty Array");
            return;
        }

        if(position < 0 || position >= rightIndex)
        {
            System.out.println("Invalid Position");
            return;
        }

        // shift
        for(int i = position; i < rightIndex - 1; i++)
        {
            array[i] = array[i + 1];
        }

        rightIndex--;       // reducing size because one element is deleted
        array[rightIndex] = 0;
    }

    // Print elements
    public void printElements()
    {
        System.out.println("index\tvalue");

        for(int i = 0; i < length; i++)
        {
            System.out.println(i + "\t" + array[i]);
        }

        System.out.println("size " + rightIndex);
    }
}