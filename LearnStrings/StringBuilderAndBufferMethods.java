package LearnStrings;

public class StringBuilderAndBufferMethods {
    public static void main(String[] args)
    {
        demoAppend();
        demoInsert();
        demoDelete();
        demoReplace();
        demoReverse();
        demoCapacity();
        demoEnsureCapacity();
        demoSetCharAt();
        demoSetLength();
        demoBufferAppend();
        demoBufferReverse();

    }

    //1) append()
    static void demoAppend()
    {
        StringBuilder sb =  new StringBuilder("Java");

        sb.append("programming");

        System.out.println(sb);

        System.out.println();
    }
    //2) - insert() --> insert text at specified index

    static void demoInsert()
    {
        StringBuilder sb =  new StringBuilder("Jva");

        sb.insert(1,"a");

        System.out.println(sb);
        System.out.println();
        
    }

    //3)delete() -- delets char from begin to end-1
    static void demoDelete()
    {
        StringBuilder sb =  new StringBuilder("Java programming");

        sb.delete(4,16);

        System.out.println(sb);
        System.out.println();
    }
    //4) replace -- replaces characters
    static void demoReplace()
    {
        StringBuilder sb =  new StringBuilder("Java");

        sb.replace(0,4,"python");

        System.out.println(sb);
        System.out.println();
    }

    //5)reverse()
     static void demoReverse()
    {
        StringBuilder sb =  new StringBuilder("Java");

        sb.reverse();

        System.out.println(sb);
        System.out.println();
    }

    //6)capacity
    static void demoCapacity()
    {
        StringBuilder sb =  new StringBuilder("Java");

        System.out.println("Capacity : " + sb.capacity());
        System.out.println();
    }

    //7)ensure Capacity
    static void demoEnsureCapacity()
    {
        StringBuilder sb =  new StringBuilder();

        sb.ensureCapacity(50);
        System.out.println("Capacity : " + sb.capacity());
        System.out.println();
    }
    //8) setCharAt()
     static void demoSetCharAt()
    {
        StringBuilder sb =  new StringBuilder("java");

        sb.setCharAt(0,'k');

        System.out.println(sb);
        System.out.println();
    }

    //9) setLength()
     static void demoSetLength()
    {
        StringBuilder sb =  new StringBuilder("programming");

        sb.setLength(7);

        System.out.println(sb);
        System.out.println();
    }
    //10) substring()
    //11) toString()

    //12) Method for string buffer
    //1)append()
    //2)reverse()

    static void demoBufferAppend()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append("programming");

        System.out.println(sb);
        System.out.println();
    }

    // 2) reverse()
    static void demoBufferReverse()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.reverse();

        System.out.println(sb);
        System.out.println();
    }
}












    
    



