import java.util.Arrays;

public class SelectionSort
    {
        public static int[] SelectionSorting(int[] array)
        {
            if(array== null || array.length==0)
            {
                return null;
            }
            for (int k = 1; k< array.length ;k++)
            {
              int key = array[k];
              int l = k-1;
              while(l>=0)
              {
                  if(array[l]>key)
                  {
                      array[l+1]=array[l];
                      l--;
                  }
              }
                array[l+1]=key;
            }
            return array;
        }

        public static void main(String[] args)
        {
            int[] array = {8,7,6,5,4};
            // int[] result = SelectionSorting(array);
            // for(int i = 0 ; i < array.length ; i++)
            // {
            //     System.out.print(array[i] + " ");
            // }
            System.out.println(Arrays.toString(SelectionSorting(array)));
        }
    }