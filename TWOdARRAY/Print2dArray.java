package TWOdARRAY;

public class Print2dArray {
    public static void main(String[] args)
    {
        int[][] data = {
                         {11, 12, 13, 14, 15},
                         {21, 22, 23, 24, 25},
                         {31, 32 ,33, 34, 35},
                         {41, 42, 43, 44, 45},
                         {51, 52, 53, 54, 55}
                        };

       print2dArray(data); 
       printRow(data , 2);  
       printColumn(data ,2);  
       printMainDaignol(data);    
       printSecondaryDaignol(data); 
       printDaignol(data);  
       printDaignolSum(data);   

 }

    static void print2dArray(int[][] data)
    {
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                System.out.print(data[row][col] + " ");
            }
            System.out.println();
        }
    }

     
    static void printRow(int[][] data , int rowNumber)
    {
         //Null check
         if(data == null)
         {
            return ;
         }

         if(rowNumber <= 0 || rowNumber > data.length)
         {
            System.out.println("Invalid row Number");
            return ;
         }
            System.out.println("printing row");
            for(int col = 0 ; col < data[rowNumber-1].length;col++ )
            {
                System.out.print(data[rowNumber - 1][col] + " ");
            }
            System.out.println();
            
    }

    static void printColumn(int[][] data , int colNumber){

        if(data == null)
         {
            return ;
         }

         if(colNumber <= 0 || colNumber > data.length)
         {
            System.out.println("Invalid col Number");
            return ;
         }
            System.out.println("printing col");
            for(int row = 0 ; row < data.length; row++ )
            {
                if(data[row].length < colNumber )
                { 
                    System.out.println("Less column in this row");
                    continue;

                }
                System.out.println(data[row][colNumber-1] + " ");
            }
            System.out.println();

    }

    static void printMainDaignol(int[][] data)
    {
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                if(row == col)
                {
                System.out.print(data[row][col]);
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

    }

    static void printSecondaryDaignol(int[][] data)
    {
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                if(col == data.length-1-row)
                {
                 System.out.print(data[row][col]);
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void printDaignol(int[][] data)
    {
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                if(row == col || col == data.length-1-row)
                   {
                    System.out.print(data[row][col]);
                   }
                   
                  else
                    System.out.print(" ");
                }

                System.out.println();
            }

        }


    static void printDaignolSum(int[][] data)
    {
        int sum = 0;
        for(int row = 0; row < data.length ; row++ )
        {
            for(int col = 0 ; col < data[row].length;col++ )
            {
                if(row == col || col == data.length-1-row)
                   {
                     sum = sum + data[row][col];
                   }
                   
                }
            }
            System.out.println(sum);

        }
    
}
