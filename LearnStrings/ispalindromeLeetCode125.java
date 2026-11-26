package LearnStrings;

//problem : Valid palindrome
//Approach : reverse String
//class used : StringBuilder
//reason : string builder provides reverse() method.
//easy to understand the logic
//Good starting approach
//Time Compl :o(n)
//Space Compl : o(n)

public class ispalindromeLeetCode125 {
    public static void main(String[] args)
    {
        //test cases - different input to test
       testPalindrome("madam");
       testPalindrome("rececar");
       testPalindrome("hello");
       testPalindrome("A man. a plan, a canal: panam");
       testPalindrome("race a car");
       testPalindrome("121");
       testPalindrome("a@1@1@A");
       testPalindrome("");

    }

    public static void  testPalindrome(String input)
    {
        boolean answer =  isPalindrome(input);

        System.out.println("Input : " + input);
        System.out.println("output : " + answer);
        
    }

    //write logic here
    //return true if palindrome

    static boolean isPalindrome( String input)
    {
        //step1) convert everything to lowecase
        //bcoz -- A and a should be treated same
        input = input.toLowerCase(); //madam java

        //step2) -- keep only letters and digits //madamjava
        //ignore : spaces , comma, full stop ,colon etc
        String cleaned = "";

        for(int i = 0 ; i < input.length() ; i++)
        {
            char currentCharcter  = input.charAt(i); //currentCharactaer = m

            if(Character.isLetterOrDigit(currentCharcter)) //Character is inbulit class that has is letter or digit method `1
            {
                cleaned = cleaned + currentCharcter;
            }

        }

        //step 3 )reverse the cleaned string

        StringBuilder builder = new StringBuilder(cleaned); // beacause string builder provides reverse() method

        String reversed = builder.reverse().toString(); //why toString() bcoz 

        //step4) comapre

        return cleaned.equals(reversed);




    }
}
