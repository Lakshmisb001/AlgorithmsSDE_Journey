package LearnStrings;

public class Learn_Strings {

    static void StringToCharArray()
    {
        //converts string to char Array
       //string is immutable,but char array is mutable
       //syntax: char[] arr = str.tpCharArray()

       String name = "Algorithm";
       char[] arr = name.toCharArray();
       System.out.println("original " + name);
       for(char x : arr)
       {
        System.out.print(x);
       }
        System.out.println();

    }

    //equals()
    //this this compaares two string for exact equality
    //actully this campares content
    //syntax: str1.equals(str2)

    static void demoEquals()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str2)); // True
        System.out.println(str2.equals(str3)); // False because consider case sensitive

    }

    static void demoEqualsIgnoreCase()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equalsIgnoreCase(str2)); // True
        System.out.println(str2.equalsIgnoreCase(str3)); // True // ignore cse sensitive
    }

    //campareTo()
    //compares two strings lexicographically
    //returns
    // 0 --> of strings lexicographically
    // <0 --> First string comes before second string
    // >0 --> First comes after second

    static void CompareTo()
    {
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "Apple";
        String str4 = "App";

        System.out.println(str1.compareTo(str2)); //-1 //65-66 = -1
        System.out.println(str2.compareTo(str1)); // 1 // 66 - 65 = 1
        System.out.println(str1.compareTo(str3)); //0 //65-65 = 0
        System.out.println(str3.compareTo(str4)); //2 
    }

    static void Trimming()
    {
        String str = "  java  ";
        String s = "  Lakki  Banakar  ";

        System.out.println(str); //prints with space
        System.out.println(str.trim()); //remove leeding and trailing space

        System.out.println(s); //prints with space
        System.out.println(s.trim()); //remove leeding and trailing space      

    }

    // static void demoSplit()
    // {
    //     String name = "java python c cpp";
    //     String[] words = name.split();

    // }

     static void demoisEmpty()
    {
        String str1 = "";
        String str2 = " ";
        String str3 = "java";
        System.out.println(str1.isEmpty()); //T
        System.out.println(str2.isEmpty());//F
        System.out.println(str3.isEmpty());//F

   }

   //substring begin and substring begin and end
   static void demosubStringBegin()
   {
      String sentence = "Programming";
      System.out.println(sentence.substring(3));

   }

   static void demosubStringBeginAndEnd()
   {
      String sentence = "Programming";
      System.out.println(sentence.substring(0,3));// between 3 and 7 7th index will not print 

   }

   //index of and last index of 
   static void demoIndexOf()
   {
    String web = "www.google.com";
    System.out.println(web.indexOf('.'));
   }

   static void demoLastIndexOf()
   {
    String web = "www.google.com";
    System.out.println(web.lastIndexOf('.' ,4));
   }
    


    //strings in build methods
    public static void main(String[] args)
    {
        StringToCharArray();
        demoEquals();
        demoEqualsIgnoreCase();
        CompareTo();
        Trimming();
       // demoSplit();
        demoisEmpty();
        demosubStringBegin();
        demosubStringBeginAndEnd();
        demoIndexOf();
        demoLastIndexOf();


    }
}
