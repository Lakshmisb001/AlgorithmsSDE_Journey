//package ARRAY;
public class CampareArrayElements {
     static void CampareNumberWithArray(int[] array ,int Number)
     {
        if(array.length == 0)
        {
            System.out.println("array is empty");
        }
        for(int i = 0 ; i < array.length ; i++)
        {
            if(Number  > array[i])
            {
                System.out.println(Number+ " > " +array[i]);
            }
            else if(Number  == array[i])
            {
                System.out.println(Number+ " == " +array[i]);
            }
            else
            {
                System.out.println(Number+ " < " +array[i]);
            }
        }
     }

    public static void main(String[] args)
    {
        int[] array = {10,20,30,40,50};
        int Number = 30;
        CampareNumberWithArray(array , Number);
    }
}
