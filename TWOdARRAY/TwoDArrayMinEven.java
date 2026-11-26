package TWOdARRAY;

public class TwoDArrayMinEven
{
    // Method 1: Using Integer.MAX_VALUE
    static int getMinEven1(int[][] A)
    {
        int MinEven = Integer.MAX_VALUE;

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                    if(A[i][j] < MinEven)
                    {
                        MinEven = A[i][j];
                    }
                }
            }
        }

        return MinEven;
    }

    // Method 2: Using boolean variable
    static int getMinEven2(int[][] A)
    {
        int MinEven = 0;
        boolean found = false;

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                    if(found == false)
                    {
                        MinEven = A[i][j];
                        found = true;
                    }

                    if(A[i][j] < MinEven)
                    {
                        MinEven = A[i][j];
                    }
                }
            }
        }

        if(found == true)
        {
            return MinEven;
        }

        return -1;
    }

    public static void main(String[] args)
    {
        int[][] A = {
            {10, 20, 30},
            {4, 8, 6},
            {15, 25, 35}
        };

        // Method 1
        System.out.println("Minimum Even (Integer.MAX_VALUE): "
                           + getMinEven1(A));

        // Method 2
        System.out.println("Minimum Even (Boolean): "
                           + getMinEven2(A));
    }
}
