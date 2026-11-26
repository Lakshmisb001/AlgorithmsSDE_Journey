package TWOdARRAY;

public class TwoDarray {

    static int  sumofElements(int[][] A)
    {
        int sum = 0;
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
            {
                sum = sum + A[i][j];
            }
        }
       
        return sum;
    }

    static int getMaxElement(int[][] A)
    {
        int max = A[0][0];
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i] .length ; j ++)
            {
                if(max < A[i][j])
                {
                    max = A[i][j];
                }
            }
        }
        return max ;
    }

     static int getMinElement(int[][] A)
    {
        int min = A[0][0];
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i] .length ; j ++)
            {
                if(min > A[i][j])
                {
                    min = A[i][j];
                }
            }
        }
        return min ;
    }

     static int[] getEvenOddElement(int[][] A)
    {

        int evenCount = 0;
        int oddCount = 0;

         for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i] .length ; j ++)
            {
                if(A[i][j] % 2 == 0)
                {
                    evenCount++;
                }
                else
                {
                oddCount++;
                }
            }
        }
        return new int[] {evenCount , oddCount} ;
 }

    static boolean iskeyFound(int[][] A , int key)
    {
        
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
            {
                if(key == A[i][j])
                {
                 return true;
                }
            }
        }
        return false;
    }

    static int getEvenSum(int[][] A)
    {
        int evenSum = 0 ;
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                 evenSum = evenSum + A[i][j];
                }
            }
        }
        return evenSum;
    }

    static void scalarMultiplication(int[][] A , int scalarElement)
    {
         for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
            {
                A[i][j] = A[i][j] * 2;
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }  
    }

    static int[] getSumOfEachRow(int[][] A)
    {
        int[] sumArray = new int[A.length];
          for(int i = 0 ; i < A.length ; i++)
        {
            int sum = 0;
            for(int j = 0 ; j < A[i].length ; j++)
            {
                sum = sum + A[i][j];
            }
           
               sumArray[i] = sum;
                      
        }  
        return sumArray;
    }

    static int[] getSumOfEachColumn(int[][] A)
    {
         int[] sumArray = new int[A[0].length];
         int col = 0;
         while(col < A[0].length)
         {
           int sum = 0;
           for(int row = 0 ; row < A.length ; row++)
            {
                sum = sum + A[row][col];
            }
           
               sumArray[col] = sum;
               col++;

         }

        return sumArray;
    }

    static int getSumOfElementsGreaterThankey(int[][] A , int key)
    {
        int Sum = 0 ;
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
            {
                if(A[i][j] >  key)
                {
                 Sum = Sum + A[i][j];
                }
            }
        }
        return Sum;     
    }

      static int[] getMaxFromEveryRow(int[][] A)
      {
         int[] MaxArray = new int[A.length];
        for(int i = 0 ; i < A.length ; i++)
        {
            int Max = A[0][0];
            for(int j = 0 ; j < A[i].length ; j++)
            {
                if(Max < A[i][j]);
                Max = A[i][j];
            }
           
               MaxArray[i] = Max;
                      
        }  
        return MaxArray;
      }

      static int getMinEven(int[][] A)
      {
        int MinEven = Integer.MAX_VALUE;
        for(int i = 0 ; i < A.length ; i++)
        {
            for(int j = 0 ; j < A[i].length ; j++)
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

      static void MultiplyMainDiagonalBy10(int[][] data)
    {
        System.out.println("Printing Main Diagonal by Multiplying 10");
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                if(row == col)
                {
                System.out.print(data[row][col] * 10);
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

    }

    static int getCountOfElementOccured(int[][] A , int Givenelement)
    {
        int count = 0;
        for(int row = 0; row < A.length ; row++ )
        {
            for(int col = 0 ; col < A[row].length;col++ )
            {
                if(Givenelement == A[row][col])
                {
                    count++;
                }
                
            }
            
        }
        return count;
    }

    static boolean SearchElementinMainDiagonal(int[][] A , int element)
    {
        for(int row = 0; row < A.length ; row++ )
        {
            for(int col = 0 ; col < A[row].length;col++ )
            {
                if(row == col)
                {
                  if(element == A[row][col])
                  {
                    return true;
                  }
                }
            }
            
        }
         return false;
    }

    //leetcode 1572
     static  int diagonalSum(int[][] mat) {
        int sum = 0;
        for(int row = 0; row < mat.length ; row++ )
        {
            for(int col = 0 ; col < mat[row].length;col++ )
            {
                if(row == col || col == mat.length-1-row)
                   {
                     sum = sum + mat[row][col];
                   }
                   
                }
            }
            return sum;
    }

    //leetcode - 867 transpose matrix (row becomes column ,column become row)

    static int[][] transpose(int[][] matrix) {

        int[][] result = new int[matrix[0].length][matrix.length];

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {

                result[col][row] = matrix[row][col];

            }
        }

        return result;
    }



    public static void main(String[] args)
    {
        int[][] A = {{3,5,9},{7,6,2},{4,8,1}};

        // sum of elements
        System.out.println("sum of elements is : " + sumofElements(A));

        //find max and min
         int Maxresult = getMaxElement(A);
         System.out.println("max element is : " + Maxresult);

         int Minresult = getMinElement(A);
         System.out.println("min element is : " + Minresult);

         //evn odd count
         int[] result = getEvenOddElement(A);
         System.out.println(result[0] +","+ result[1]);

         //search key
         boolean result1 = iskeyFound(A , 22);
         System.out.println("Search key found: " + result1);

         // sum of all even elemnets
         System.out.println("sum of all even elements : " + getEvenSum(A));

         //Scalar Matrix 
        // int scalarElement = 2;
        // scalarMultiplication(A,scalarElement);

        //sum of each row 
        int[] result3 = getSumOfEachRow(A);
        System.out.println("Sum of each row : ");
         for(int i = 0 ; i < result3.length ; i++)
        {
            System.out.print(result3[i] + " ");
        } 
        System.out.println(); 
        
        //sum of each column
        int[] result4 = getSumOfEachColumn(A);
        System.out.println("Sum of each column : ");
         for(int i = 0 ; i < result4.length ; i++)
        {
            System.out.print(result4[i] + " ");
        } 
        System.out.println();


        //Sum of elements greater than 50
        System.out.println("sum of elements greater than key : " + getSumOfElementsGreaterThankey(A ,6));

       //Find Max present in every row 
        System.out.println("Max From  every row: ");
        int[] result5 = getMaxFromEveryRow(A);
         for(int i = 0 ; i < result5.length ; i++)
        {
            System.out.print(result5[i] + " ");
        } 
        System.out.println(); 

        // Find min even 
        System.out.println("min even in 2Darray: " + getMinEven(A));

        //mutilply main daignol by 10
        MultiplyMainDiagonalBy10(A);

        //count how many times an element occur
        System.out.println("count how many times an element occur : " + getCountOfElementOccured(A , 9));

        //Search Element only in main Daigonal 
        System.out.println("Search Element found :" + SearchElementinMainDiagonal(A , 1));

        //leetcode - 1572 diagnol sum

        System.out.println("diagonal Sum is : " +diagonalSum(A));

        // Printing transpose matrix
        int[][] result6 = transpose(A);
        for (int row = 0; row < result6.length; row++) {
            for (int col = 0; col < result6[row].length; col++) {
                System.out.print(result6[row][col] + " ");
            }
            System.out.println();
        }

    }
}
