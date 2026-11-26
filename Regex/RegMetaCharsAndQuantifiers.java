package Regex;
public class RegMetaCharsAndQuantifiers {
    public static void main(String[] args)
    { 
        //meta chars
        demoMatachOneDigit();
        demoOneWordMatch();
        demoNoDigitMatch();
        demoOneSpace();
        demoNonSpaceChar();
        demoNonWordChar();

        //Quatifires 
        demoStarQuant();
        demoPlusQuant();
        demoExactCount();
        demoMinMaxCount();
        demoQstnMarkQuant();

    }

    static void demoMatachOneDigit()
    {
        String a = "8";

        System.out.println(a.matches("\\d")); //true
        System.out.println("A".matches("\\d")); //false
        System.out.println();

    }

    // \w--matches one word char
    static void demoOneWordMatch()
    {

        System.out.println("A".matches("\\w")); //true
        System.out.println("9".matches("\\w")); //true
        System.out.println("@".matches("\\w")); //f
        System.out.println("_".matches("\\w")); //t
         System.out.println();

    }

    // \D
    static void demoNoDigitMatch()
    {
      

        System.out.println("A".matches("\\D")); // t
        System.out.println("5".matches("\\D")); // f
        System.out.println();

    }

    // \s
    static void demoOneSpace()
    {
        System.out.println(" ".matches("\\s")); //  t
        System.out.println("A".matches("\\s")); // f
         System.out.println();

    }

// \D
    static void demoNonSpaceChar()
    {
        System.out.println("A".matches("\\S")); //t
        System.out.println(" ".matches("\\S")); //f
        System.out.println();

    }

// \W -- mataches special character(non word char)

    static void demoNonWordChar()
    {
        System.out.println("@".matches("\\W")); //t
        System.out.println("#".matches("\\W")); //t
        System.out.println("A".matches("\\W")); //f
        System.out.println();

    }

    //Quatifiers - tell how many chars to match
    //1) star quatifier -- 0 or more

    static void demoStarQuant()
    {
        String s1 = "abcbbaac";
        String s2 = "";
        String s3 = "abc7";

        System.out.println(s1.matches("[abc]*")); //t
        System.out.println(s2.matches("[abc]*")); //t
        System.out.println(s3.matches("[abc]*")); //f
        System.out.println();


    }

     //Quatifiers - tell how many chars to match
    //2) plus quatifier -- 1 or more

    static void demoPlusQuant()
    {
        String s1 = "abc";
        String s2 = "";
        String s3 = "aaabbb";

        System.out.println(s1.matches("[abc]+")); //t
        System.out.println(s2.matches("[abc]+")); //f
        System.out.println(s3.matches("[abc]+")); //t
        System.out.println();

    }

    //Quatifiers - tell how many chars to match
    //3) exact count

    static void demoExactCount()
    {
        String s1 = "acc";
        String s2 = "ab";
        String s3 = "abcd";

        System.out.println(s1.matches("[abc]{3}")); //t
        System.out.println(s2.matches("[abc]{3}")); //f
        System.out.println(s3.matches("[abc]{3}")); //f
         System.out.println(s3.matches("[abcd]{4}")); //t
        System.out.println();

    }

    //Quatifiers - tell how many chars to match
    //4) {min , max} -- check within range

    static void demoMinMaxCount()
    {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}")); //t
        System.out.println(s2.matches("[abc]{3,7}")); //f
        System.out.println(s3.matches("[abc]{3,7}")); //f
        System.out.println();

    }

    //Quatifiers - tell how many chars to match
    //5) Question mark -- check for 0 or 1

    static void demoQstnMarkQuant()
    {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";

        System.out.println(s1.matches("ab?c")); //t
        System.out.println(s2.matches("ab?c")); //f
        System.out.println(s3.matches("ab?c")); //f
        System.out.println(s3.matches("abb?c")); //t
        System.out.println(s3.matches("ab?b?c")); //t


        System.out.println();

    }















    
    
}
