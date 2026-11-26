package LearnStrings;

public class LengthOfLastWord {
    public static void main(String[] args)
    {
        String s = "Hello World";
        int count = 0;
        int i = s.length() -1 ; 

        //ignore trailinf spaces

        while(i >= 0 && s.charAt(i) == ' ')
        {
          i--;
        }

        //count last word
        while(i >=0 && s.charAt(i) != ' ')
        {
            count++;
            i--;
        }

        System.out.println(count);
    }

    

}
