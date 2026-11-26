package LearnStrings;

//leetcode: 12t
//Approc : build clena string using string builder
//reason : Avoid creating multiples string objects while cleaning
//TC : o(n)
//sc : 

public class ispalindromeLeetcode125Approach2 {
    public static void main(String[] args)
    {
       testPalindrome("madam");
       testPalindrome("Madam");
       testPalindrome("12321");
       testPalindrome("A1@b#b@1a");

    //    testPalindrome("rececar");
    //    testPalindrome("hello");
    //    testPalindrome("A man. a plan, a canal: panam");
    //    testPalindrome("race a car");
    //    testPalindrome("121");
    //    testPalindrome("a@1@1@A");
    //    testPalindrome("");

    }

    //test one input string
     public static void  testPalindrome(String input)
    {
        boolean answer =  isPalindrome(input);

        System.out.println("Input : " + input);
        System.out.println("output : " + answer);
        
    }

    //Logic here -- return true if palindrome
    static boolean isPalindrome( String input)
    {
        //step1) convert everything to lowecase
        //bcoz -- A and a should be treated same
        input = input.toLowerCase(); 

        //step 2( use string builder as it has append() method to aviod creting new string to )

        StringBuilder cleaned = new StringBuilder();
        for(int i = 0 ; i < input.length() ; i++)
        {
            char currentCharcter  = input.charAt(i); 

            if(Character.isLetterOrDigit(currentCharcter)) //Character is inbulit class that has is letter or digit method `1
            {
                cleaned.append(currentCharcter);
            }

        } 

        //reverse
        StringBuilder reversedbuilder = new StringBuilder(cleaned); // beacause string builder provides reverse() method

        reversedbuilder.reverse().toString(); //why toString() bcoz it ks in string class

        //compare
        return cleaned.toString().equals(reversedbuilder.toString());

    }

}
