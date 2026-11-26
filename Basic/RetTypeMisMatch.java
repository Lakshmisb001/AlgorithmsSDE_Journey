public class RetTypeMisMatch {
    static int add()
    {
        //return "Hello";
        return 1;
    }
    public static void main(String[] args){
        System.out.println(add());
    }
}

//this above code shows RetTypeMisMatch



 //1st method replace int with String
 /* 
 static String add()
    {
        return "Hello";
    }
        */



 // 2nd method return some numbers not the string
  /*static int add()
    {
        return 1;
    }
        */