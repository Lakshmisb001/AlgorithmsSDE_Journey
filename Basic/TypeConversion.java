//Type promotion or Type conversion

// Golden Rules
//1)byte,short and char are always promoted to int
//bfr airthmetic opreation

//2)if the oprends of differnt types,java promotes the smaller
//type to the widest type in the expression

//3)the result of the expression is of that promoted type


public class TypeConversion {
    public static void main(String[] args)
    {
        System.out.println("demo of byte and byte");
        byte a = 10;
        byte b = 20;

       // byte c = a+b; --> wrong,lossy conversion
       int c = a+b; //Type Conversion/type promotion
       System.out.println(c);


    System.out.println("demo of byte and short");
        byte d = 10;
        short e = 20;

       // byte f = d+e; --> wrong,lossy conversion
       int f = d+e; //Type Conversion
       System.out.println(f);


    // demo short and short

    short g = 10;
    short h = 20;
    int i = g+h;
     System.out.println(i);
    


    // demo char and char

    char j =  10;
    char k = 20;
    int l = j+k;
     System.out.println(l);

    // demo byte and char
       
    byte m = 10;
    char n = 20;
    int o = m+n;
     System.out.println(o);

     // demp byte and long
     byte c1 = 12;
     long c2 = 10;
     long c3 = c1+c2;
     System.out.println(c3);

    // demo short and char
      short p = 10;
      char q =  20;
      int r = p+q;
       System.out.println(r);

    // demo short and int
     short e1 = 10;
     int e2 = 30;
     int e3 = e1+e2;
     System.out.println(e3);

    // demo int and int
     int s = 10;
     int t = 20;
     long u = s+t;
    System.out.println(u);
  
    // demo int and long 
    int w = 10;
    long x = 20;
    long y = w+x;
    System.out.println(y);

    // demo long and float
    long a1 =  1234567890L;
    float a2 = 13.5f;
    float a3 =  a1+a2;
    System.out.println(a3);

    // demo float and double
     float b1 = 14.5f;
     double b2 = 14.5;
     double b3 = b1+b2;
     System.out.println(b3);

    // demo char and int 
       char d1 = 123;
       int d2 = 12;
       int d3 = d1+d2;
       System.out.println(d3);
     

    
    

    }
}
