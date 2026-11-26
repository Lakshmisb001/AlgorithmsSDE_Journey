package TWOdARRAY;

public class SumOfEachColumn {
    static int[] getSumOfEachColumn(int[][] A)
{
    int maxCol = 0;

    for(int i = 0; i < A.length; i++)
    {
        if(A[i].length > maxCol)
        {
            maxCol = A[i].length;
        }
    }

    int[] sumArray = new int[maxCol];

    int col = 0;

    while(col < maxCol)
    {
        int sum = 0;

        for(int row = 0; row < A.length; row++)
        {
            if(col < A[row].length)
            {
                sum = sum + A[row][col];
            }
        }

        sumArray[col] = sum;
        col++;
    }

    return sumArray;
}

    public static void main(String[] args)
    {
        int[][] A = {{3,5,9},{6,2},{4}};
        int[] result4 = getSumOfEachColumn(A);
        System.out.println();
        System.out.println("Sum of each column : ");
         for(int i = 0 ; i < result4.length ; i++)
        {
            System.out.print(result4[i] + " ");
        } 
    }
}
