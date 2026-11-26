package LearnStrings;
//problem: decode compressed string
//input : a3b4c2
//output : aaabbbbcc
//Assumption:


public class DecodeCompString {
    public static void main(String[] args)
    {
        testdecode("a3b4c2");
        testdecode("x1y5");
       // testdecode("a12b16c123");
        testdecode("m2n3");
    }

    public static void testdecode(String input)
    {
        System.out.println("Input : " + input);
        System.out.println("output : " + decode(input));
    }

    static String decode(String input)
    {
       StringBuilder answer = new StringBuilder(); 

       for(int i = 0; i < input.length() ; i = i+2)
       {
         //Read chars
         char currentCharacter = input.charAt(i);

         //Read digits
         //int number = '3' -'0'  51-48 = 3
         //number = number * 10 +(input.charAt(i) -'0') --any type input ex:"a12b16c123" 
         int number = input.charAt(i+1) - '0'; //parsing - converting one format to other


         //append
         for(int count = 1; count <= number ; count++)
         {
            answer.append(currentCharacter);
         }

       }

       return answer.toString(); 
    }
}
