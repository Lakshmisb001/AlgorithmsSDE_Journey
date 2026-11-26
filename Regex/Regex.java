package Regex;

public class Regex {
    public static void main(String[] args)
    {
        //regex dot
        //dot matches any character expect new line
        String text = "a";
        System.out.println(text.matches(".")); // any character  - dot mataches any character, so output is true
        
        //[abc] 
        //true for a or b or c
        System.out.println(text.matches("[abc]")); //evrything should be in string //true

        //[abc][vz] -- first position a or b or c and second position is v or z
        //needs two char like av,az,bv,bz,cv,cz
        System.out.println(text.matches("[abc][vz]"));

        //[^abc]
        //true other than abc -> (^abc - means not abc) means it accepts everything other than abc
        System.out.println(text.matches("[bc]"));

        //[a-z1-7]
        //match all lowercse and 1 to 7 digit
        System.out.println(text.matches("[a-z1-7]"));

        //A|B
        //
        System.out.println(text.matches("[a-z1-7]"));

        //xz
        //
        System.out.println(text.matches("[xz]"));




        




    }
}
