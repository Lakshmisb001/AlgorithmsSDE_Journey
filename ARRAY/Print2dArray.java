public class Print2dArray {
    

    public static void main(String[] args){
        int[][] A = {{1,2,3,10} , {4,5 ,6} , {7,8 ,9} }; 

        System.out.println(A); // print refernce address

        System.out.println(A.length);

        System.out.println(A[0].length);

        System.out.println(A[1].length);

        // for(int i = 0 ; i < A.length ; i++) // this accesses the references
        // {
        //     for(int j = 0 ; j < A.length ; j++) // this accesses the elements
        //     {
        //         System.out.print(A[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        //using for each

        for(int[] x : A) // passed refernce to x
        {
            for(int y : x ) // y will have elements in x
            {
              System.out.print(y+ " ");
            }
            System.out.println();
        }
    }
}


