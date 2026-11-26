import java.util.Scanner;
class Matrix
{
public static void main(String args[])
{
int n,i,j;
Scanner in = new Scanner(System.in);
System.out.println("Enter the matrix order N");
n = in.nextInt();
int mat1[][] = new int[n][n];
int mat2[][] = new int[n][n];
int res[][] = new int[n][n];
System.out.println("Enter the elements of matrix1");
for ( i= 0 ; i < n ; i++ )
{

for ( j= 0 ; j < n ;j++ )
mat1[i][j] = in.nextInt();
}
System.out.println("Enter the elements of matrix2");
for ( i= 0 ; i < n ; i++ )
{
for ( j= 0 ; j < n ;j++ )
mat2[i][j] = in.nextInt();
}
for ( i= 0 ; i < n ; i++ )
for ( j= 0 ; j < n ;j++ )
res[i][j] = mat1[i][j] + mat2[i][j] ;
System.out.println("Sum of matrices:-");
for ( i= 0 ; i < n ; i++ )
{
for ( j= 0 ; j < n ;j++ )
System.out.print(res[i][j]+"\t");
System.out.println();
}
}

}
