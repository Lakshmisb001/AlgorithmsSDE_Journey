//package OPERATORS;
public class time
{
    public static void main(String[] ags)
    {
        int seconds = 3600;
        int minutes;
        int hour;
        minutes = seconds/60;
        hour =seconds/(60*60);
        int  minuteToseconds = minutes*60;
        int hourToseconds = hour*(60*60);
        System.out.println("seconds to minutes:"+minutes);
        System.out.println("seconds to hour:"+hour);
        System.out.println("minutes to seconds :"+minuteToseconds);
        System.out.println("hour to seconds:"+hourToseconds);
    }
}