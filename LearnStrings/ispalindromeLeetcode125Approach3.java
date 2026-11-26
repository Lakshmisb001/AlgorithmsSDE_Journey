package LearnStrings;

// two pointer approch class used is string
//Approach 3 : best approach using string and two pointers
//reason : only traversal is required , no extra objects
//Tc : O(n)
//sc = O(1)

public class ispalindromeLeetcode125Approach3 {
    public static void main(String[] args)
    {
        testPalindrome("Madam");
        testPalindrome("A,,,b,,,A");
        testPalindrome("hello");
        testPalindrome("");
        testPalindrome("GaDaG"); 
        testPalindrome("12321");
        testPalindrome("A1@b#b@1a");
    }

    //test one input string
     public static void  testPalindrome(String input)
    {
        boolean answer =  ispalindrome(input);

        System.out.println("Input : " + input);
        System.out.println("output : " + answer);
        
    }

    static boolean ispalindrome(String input)
    {
        //convert to lowercase first
        input = input.toLowerCase();

        //two pointer starts here
        int left = 0;
        int right = input.length() -1;

        while(left < right) //overall traversal
        {
            //ignore non letters from left

            // Why use while instead of if?
            // Initially, we may think that if is enough to skip a special character.
            // But if there are multiple consecutive special characters,
            // if skips only one character, whereas while skips all consecutive
            // non-alphanumeric characters until it finds a letter or digit.
            //
            // Example: "A,,,b,,,A"
            // Here, multiple commas are present.
            // So we need while to skip all commas before comparing characters.

            //if → Skip only one special character.
            //while → Skip all consecutive special characters.

            while(left < right && !Character.isLetterOrDigit(input.charAt(left)) )
            {
                left++;
            }

            //ignore non letters from right
            while(left < right && !Character.isLetterOrDigit(input.charAt(right)) )
            {
                right--;
            }

            //compare
            if(input.charAt(left) != input.charAt(right))
            {
                return false;
            }

            left++;
            right--;
        }

       return true;

    }
}
