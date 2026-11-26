package CHAR_ARRAY_PRACTICE;

public class LowerToUpper {

    static char[] ConvertLowerToUppercase(char[] arr)
    {
        char[] result = new char[arr.length];

        for(int i = 0 ; i < arr.length ; i++)
        {
            if(arr[i] >= 97 && arr[i] <= 122)
            {
                arr[i] = (char)(arr[i] - 32);
                result[i] = arr[i];
            }
            else
            {
                 result[i] = arr[i];
            }
        }  
      return result;
    }
    public static void main(String[] args)
    {
        char[] ch = new char[5];
        ch = new char[]{'c', 'o', 'D', 'e'};
        char[] result = ConvertLowerToUppercase(ch);
        for(int i = 0 ; i < result.length ; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
}
