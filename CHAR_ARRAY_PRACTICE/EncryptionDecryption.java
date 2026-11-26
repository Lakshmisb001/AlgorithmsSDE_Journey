package CHAR_ARRAY_PRACTICE;

public class EncryptionDecryption {

    static void PrintMessage(char[] message)
    {
      for(int i = 0 ; i < message.length ; i++)
      {
        System.out.print(message[i]);
      }
        
    }

    static void encryption(char[] message)
    {
        for(int i = 0; i < message.length ; i++)
        {
            if(message[i] =='a' || message[i] =='e' || message[i] =='i' || message[i] =='o' || message[i] =='u' || 
            message[i] =='A' ||message[i] =='E' || message[i] =='I' || message[i] =='O' || message[i] == 'U' )
            {
                 message[i] = '*';
            } 

        }
        
    }

    static void encryption2(char[] message)
    {
        for(int i = 0; i < message.length ; i++)
        {
            if(message[i] =='A'  || message[i] =='a' )
            {
                 message[i] = '*';
            } 
            else if (message[i] =='E'  || message[i] =='e' )
            {
                message[i] = '@';
            }
            else if (message[i] =='I'  || message[i] =='i' )
            {
                message[i] = '#';
            }
             else if (message[i] =='O'  || message[i] =='o' )
            {
                message[i] = '$';
            }
             else if (message[i] =='U'  || message[i] =='u' )
            {
                message[i] = '&';
            }
            else
                continue;
        }  
  }

    static void encryption3(char[] message)
    {
       for(int i = 0 ; i < message.length ; i++)
       {
          message[i] =  (char)( message[i] + 10 + (message.length - i ));
          
       }
    }

    static void Decryption(char[] message)
    {
         for(int i = 0 ; i < message.length ; i++)
       {
          message[i] =  (char)( message[i] - 10 - (message.length - i ));
          
       }
    }





    public static void main(String[] args)
    {
       // char[] Array = {'H' , 'i' , 'H' , 'a' , 'm' , 'z' ,'a'};
       String words = "Hi Hamza How are you ?";
       char[] message = words.toCharArray();
       PrintMessage(message);
       System.out.println();

    // encryption(message);
    // PrintMessage(message);

    // encryption2(message);
    // PrintMessage(message);
    // System.out.println();

       encryption3(message);
       PrintMessage(message);

       System.out.println();

       Decryption(message);
       PrintMessage(message);

   

    }
}
