package TWOdARRAY;

public class BoundaryElements {
    // static int[][] MatMultiplication(int[][] A )
    // {
    //     for(int row = 0 ; row < A.length ; row++)
    //     {
    //         for(int col = 0 ; col < A[row].length ; col++ )
    //         {
    //              if(row > 0 && row < A.length-1 
    //                 || col > 0 && col < A.length -1)
    //                 {
                        
    //                 }
                 
    //         }
    //     }
    //     return A;
    // }
    public static void main(String[] args)
    {
        int[][] A = {{3,5,9} ,{7,6,2 },{4,8,1}};
        //int[][] result = MatMultiplication(A);
        for(int row = 0 ; row < A.length ; row++)
        {
            for(int col = 0 ; col < A[row].length ; col++)
            {
                if(row > 0 && row < A.length-1 
                    || col > 0 && col < A.length -1)
                    {
                        System.out.print(" ");
                    }
                    else
                    {
                       System.out.print(A[row][col]);
                    }
            }
            System.out.println();
        }
    }
}
