package LearnStrings;
public class LargeChar {

    static char getLargeCharInString(String str)
    {
        char largest = str.charAt(0);
        for(int i = 1 ; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch > largest)
            {
                largest = ch;
            }
        }
        return largest;
    }

    static char getLargeChar(char[] ch)
    {
        char largest = ch[0];
        for(int i = 1 ; i < ch.length; i++)
        {
           
            if(ch[i] > largest)
            {
                largest = ch[i];
            }
        }
        return largest;
    }
    public static void main(String[] args)
    {
         String str = "zava";
         char[] ch = {'j', 'a', 'v' ,'s'};
         System.out.println(getLargeCharInString(str));
         System.out.println(getLargeChar(ch));
         

    }
}
