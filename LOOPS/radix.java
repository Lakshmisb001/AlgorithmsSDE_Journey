// 
package LOOPS;

import java.util.Scanner;

public class radix 
{
    public static void main(String[] args)
    { 
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number :");
     String number = sc.next();  //"127"
     boolean octal = true; //assume that the number is octal
     
     for(int i = 0; i <= number.length()-1 ; i++ )
     {  
      //octal = true;
      char ch = number.charAt(i);
      if(ch < '0' || ch > 'A')
      {
        octal = false;
        break;
      }
    
    
      if(octal)
      {
      System.out.println(  " Yes it is octal and Radix = 8");
      }
      else
      {
       System.out.println( " It is not octal ");
      }
     
    }
    sc.close();
  } 
}
