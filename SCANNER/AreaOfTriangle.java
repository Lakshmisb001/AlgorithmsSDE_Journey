package SCANNER;
import java.util.*;
public class AreaOfTriangle 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int Height;
        int Base;
        int AreaOfTriangle;
        System.out.println("Enter the Height and Base :");
        Height=sc.nextInt();
        Base = sc.nextInt();
        AreaOfTriangle = (Height*Base)/2;
        System.out.println("Area of Triangle:"+ AreaOfTriangle);

    }
}
