package LOOPS;

import java.util.Scanner;

public class RadixAll {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        String number = sc.next();

        boolean binary;
        boolean octal;
        boolean decimal;
        boolean hexadecimal;

        // ================= BINARY =================

        for(int i = 0; i <= number.length()-1; i++) 
        { 
            binary = true; 
 
            char ch = number.charAt(i); 
 
            if(ch < '0' || ch > '1') 
            { 
                binary = false; 
                //break; 
            } 
 
            if(binary) 
            { 
                System.out.println(ch + " Yes it is binary and Radix = 2"); 
            } 
            else 
            { 
                System.out.println(ch + " It is not binary"); 
            } 
        }


        // ================= OCTAL =================

        for(int i = 0; i <= number.length()-1; i++) 
        { 
            octal = true; 
 
            char ch = number.charAt(i); 
 
            if(ch < '0' || ch > '7') 
            { 
                octal = false; 
                //break; 
            } 
 
            if(octal) 
            { 
                System.out.println(ch + " Yes it is octal and Radix = 8"); 
            } 
            else 
            { 
                System.out.println(ch + " It is not octal"); 
            } 
        }


        // ================= DECIMAL =================

        for(int i = 0; i <= number.length()-1; i++) 
        { 
            decimal = true; 
 
            char ch = number.charAt(i); 
 
            if(ch < '0' || ch > '9') 
            { 
                decimal = false; 
                //break; 
            } 
 
            if(decimal) 
            { 
                System.out.println(ch + " Yes it is decimal and Radix = 10"); 
            } 
            else 
            { 
                System.out.println(ch + " It is not decimal"); 
            } 
        }


        // ================= HEXADECIMAL =================

        for(int i = 0; i <= number.length()-1; i++) 
        { 
            hexadecimal = true; 
 
            char ch = number.charAt(i); 
 
            if((ch >= '0' && ch <= '9') || 
               (ch >= 'A' && ch <= 'F') || 
               (ch >= 'a' && ch <= 'f')) 
            { 
                hexadecimal = true; 
            } 
            else 
            { 
                hexadecimal = false; 
                //break; 
            } 
 
            if(hexadecimal) 
            { 
                System.out.println(ch + " Yes it is hexadecimal and Radix = 16"); 
            } 
            else 
            { 
                System.out.println(ch + " It is not hexadecimal"); 
            } 
        }

        sc.close();
    }
}

