package TWOdARRAY;

public class MatrixMultiplication {

    static int[][] MatMultiplication(int[][] A ,int[][] B)
    {
        int[][] C = new int[A.length][B.length];
        for(int row = 0 ; row < A.length ; row++)
        {
            for(int col = 0 ; col < B[row].length ; col++ )
            {
                for(int k = 0; k < B[0].length ; k++)
                {
                   C[row][col] +=  A[row][k] * B[k][col]; // add (+) every element after mutiplication 
                }
            }
        }
        return C;
    }
    public static void main(String[] args)
    {
        int[][] A = {{3,5,9} ,{7,6,2 },{4,8,1}};
        int[][] B = {{1,0,0,} ,{0,1,0} ,{0,0,1}};
        int[][] result = MatMultiplication(A , B);
        for(int i = 0 ; i < result.length ; i++)
        {
            for(int j = 0 ; j < result[i].length ; j++)
            {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
