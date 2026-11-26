package LAB;
import java.util.*;
public class AddMatrices
{
     int[][] SumOfTwoMatrices(int n , int[][] mat1 , int[][] mat2)
    {
       int[][] sum = new int[n][n];
       for(int i = 0 ; i < n ; i++)
      {
        for(int j = 0 ; j < n ; j++)
        {
             sum[i][j] = mat1[i][j] + mat2[i][j];
        }
      }
      return sum;
  
    }
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the size of matrix");
      int n = sc.nextInt();
      
      System.out.println("Enter the mat1");
      int[][] mat1 = new int[n][n];
      int i;
      int j;
      for(i = 0 ; i < n ; i++)
      {
        for(j = 0 ; j < n ; j++)
        {
             mat1[i][j] = sc.nextInt();
        }
      }
      System.out.println("Enter the mat2");
      int[][] mat2 = new int[n][n];
      for(i = 0 ; i < n ; i++)
      {
        for(j = 0 ; j < n ; j++)
        {
             mat2[i][j] = sc.nextInt();
        }
      }
       
      AddMatrices obj = new AddMatrices();
      int[][] result = obj.SumOfTwoMatrices(n, mat1, mat2);

     for(i = 0; i < n; i++)
     {
     for(j = 0; j < n; j++)
     {
        System.out.print(result[i][j] + " ");
     }
     System.out.println();
    }

    }
}