package CHAR_ARRAY;

public class Demonstartion {

     static void DemonstartionOfDefalutValue()
    {
        System.out.println("Demonstartion Of Defalut Value of Char Array");
        char[] temp = new char[4];
        for(int i = 0 ; i < temp.length ; i++)
        {
            System.out.print((int)temp[i] + " ");
        }
        System.out.println();   
    }

    static void HowToIinitialize()
    {
        System.out.println("Iinitialize of char Array");
        char[] temp = {'a' ,'l' ,'g','o'};
        for(int i = 0 ; i < temp.length ; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();
    }

    static void PrintLengthOfCharArray()
    {
        char[] temp = {'a' ,'l' ,'g','o'};
        System.out.print("Length of char Array : " + temp.length + " ");
        System.out.println();
    }

    // Demonstaration of ASCII Value Stored As CharArray
    static void ASCIIValueStoredAsChar()
    {
        System.out.println("ASCII values as character");
        char[] temp = {65,66,67,68};
        for(int i = 0 ; i < temp.length ; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();
    }

    static void PartailInitialsization()
    {
        System.out.println("Partial Initization and printing ");
        char[] temp = new char[5];

        temp[0] = 'A';
        temp[1] = 'B';

        for(int i = 0 ; i < temp.length ; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();   
    }

    static void CreationOfString()
    {
        System.out.println("Creation Of String , printing length");
        String name = "Lakshmi";
        System.out.println(name);
        System.out.println(name.length());
    }

    static void PrintNextChar()
    {
        char ch = 'A';
        System.out.println((char)(ch+1));
    }

    static void PrintPrevChar()
    {
        char ch = 'B';
        System.out.println((char)(ch-1));
    }

    static void UpperToLower()
    {
       char ch = 'B';
        System.out.println((char)(ch+32));
    }

    static void  LowerToUpper()
    {
        char ch = 'g';
        System.out.println((char)(ch-32));
    }

     static void  isUpperCase()
    {
        char ch = 'C';
        if(ch >= 'A' && ch <= 'Z')
            {
                System.out.println("given character is uppercase");
            }
            else
            {
                System.out.println("given character is Lowercase");
            }
    }

     //print char at even indices of charArray
        static void PrintCharAtEvenIndices()
        {
            char[] temp = {'J' ,'A' ,'V','A'};
            for(int i = 0; i <temp.length ; i++)
            {
                if(i % 2 == 0)
                {
                    System.out.println("Index : " + i + " : " +temp[i]);
                }
            }
        }

        static void PrintCharAtEvenIndicesInString()
        {
            String temp = "Java";
            System.out.println();

            for(int i = 0; i <temp.length() ; i++)
            {
                if(i % 2 == 0)
                {
                    System.out.println("Index : " + i + " : " +temp.charAt(i));
                }
                
            }

        }

         //print the middle character if the String length is odd otherwise print two middle character
        static void PrintMiddleChar()
        {
          char[] temp = {'j' ,'a' ,'v' ,'a'};
          if(temp.length % 2 == 1)
          {
               System.out.println("Middle : " + temp[temp.length/2]);
          }
          else{
            System.out.println("Two middle :" + temp[temp.length/2] + " " + temp[temp.length/2-1] );
          }
        }

        static void PrintMiddleCharInString()
        {
          String name = "jay";
          if(name.length() % 2 == 1)
          {
               System.out.println("Middle : " + name.charAt((name.length()/2)));
          }
          else{
            System.out.println("Two middle :" + name.charAt((name.length()/2)) + " " + name.charAt((name.length()/2 - 1)) );
          }
        }

        static void PrintCharAtOddIndicesInString()
        {
            String temp = "Jaya";
            System.out.println();

            for(int i = 0; i <temp.length() ; i++)
            {
                if(i % 2 != 0)
                {
                    System.out.println("Index : " + i + " : " +temp.charAt(i));
                }
                
            }
        }

         static void PrintCharAtOddIndices()
        {
            char[] temp = {'J' ,'A' ,'Y','A'};
            for(int i = 0; i <temp.length ; i++)
            {
                if(i % 2 != 0)
                {
                    System.out.println("Index : " + i + " : " +temp[i]);
                }
            }
        }






    
    public static void main(String[] args)
    {
        DemonstartionOfDefalutValue();
        HowToIinitialize();
        PrintLengthOfCharArray();
        // Demonstaration of ASCII Value Stored As CharArray
        ASCIIValueStoredAsChar();
        PartailInitialsization();
        CreationOfString();
        //printing next char
        PrintNextChar();
        PrintPrevChar();
        UpperToLower();
        LowerToUpper();
        isUpperCase();

        //print char at even indices of charArray
        PrintCharAtEvenIndices();

        //String version print chars At even indices
        PrintCharAtEvenIndicesInString();

        //print the middle character if the String length is odd otherwise print two middle character
        PrintMiddleChar();
        PrintMiddleCharInString();

        PrintCharAtOddIndices();
        PrintCharAtOddIndicesInString();

        


    }
}
