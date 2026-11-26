
package LearnStrings;

public class RegexPractice {

    // 1. Extract username and domain
    static void extractEmail()

    {
        String email = "lakshmi@gmail.com";

        String username = email.replaceAll("@.*", "");
        String domain = email.replaceAll(".*@", "");

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);
    }

    // 2. Check hexadecimal or binary
    static void checkHexa()
    {
        String str = "12AF";

        if(str.matches("[0-9A-Fa-f]+"))
            System.out.println("Hexadecimal");
        else
            System.out.println("Not Hexadecimal");
    }

    static void checkBinary()
    {
        String str = "10101";

        if(str.matches("[01]+"))
            System.out.println("Binary");
        else
            System.out.println("Not Binary");
    }

    // 3. Check date format
    static void checkDate()
    {
        String date = "01/12/2000";

        if(date.matches("\\d{2}/\\d{2}/\\d{4}"))
            System.out.println("Correct Date Format");
        else
            System.out.println("Wrong Date Format");
    }

    // 4. Remove special characters using StringBuilder
    static void removeSpecial()
    {
        StringBuilder sb = new StringBuilder("Hello@Java#123!");

        String result = sb.toString().replaceAll("[^a-zA-Z0-9 ]", "");

        sb = new StringBuilder(result);

        System.out.println(sb);
    }

    // 5. Remove extra spaces using StringBuffer
    static void removeSpaces()
    {
        StringBuffer sb = new StringBuffer("Hello     Java     World");

        String result = sb.toString().replaceAll("\\s+", " ").trim();

        sb = new StringBuffer(result);

        System.out.println(sb);
    }

    // 6. Count words
    static void countWords()
    {
        String str = "Hello Java Programming";

        String words[] = str.split("\\s+");

        System.out.println("Word Count: " + words.length);
    }

    public static void main(String[] args)
    {
        extractEmail();

        checkHexa();

        checkBinary();

        checkDate();

        removeSpecial();

        removeSpaces();

        countWords();
    }
}
                    