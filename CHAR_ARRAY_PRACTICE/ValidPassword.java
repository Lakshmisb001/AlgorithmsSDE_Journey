package CHAR_ARRAY_PRACTICE;

public class ValidPassword {

    static void  CheckValidPassword(char[] p)
    {
        if(p == null || p.length == 0)
        {
            System.out.println("password is null");
        }
        boolean isUpperFound = false;
        boolean isDigitFound = false;
        boolean isSpecialCharFound = false;
       // boolean isEightCharFound = false;

        if(p.length < 8)
        {
            System.out.println("atlest 8 char reqired");
            return;
        }

        for(int i = 0 ; i < p.length ; i++ )
        {
            if(p[i] >= 'A' && p[i] <= 'Z')
            {
                isUpperFound = true;
                continue;
            }

            else if(p[i] >= '0' && p[i] <= '9')
            {
                isDigitFound = true;
                continue;
            }

            else if(p[i] == '_' || p[i] == '@')
            {
                isSpecialCharFound = true;
                continue;
            }
        }

        if(isUpperFound == false)
        {
            System.out.println("atleast one UpperCase Character is required");
        }
        else if (isDigitFound == false)
        {
             System.out.println("atleast one digit  is required");
        }
        else if (isSpecialCharFound == false)
        {
            System.out.println("atleast one Special Character  is required");
        }

        else
        {
           System.out.println(" Password is Valid ");
        }
            
    }

    public static void main(String[] args)
    {
        char[] password = {'L' , 'a', 'k' ,'s', 'm', 'i' , '@' ,'2'};
        
        CheckValidPassword(password);
    }
    
}
