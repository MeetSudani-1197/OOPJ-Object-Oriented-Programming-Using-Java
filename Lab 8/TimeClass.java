import java.util.Scanner;
class Time
{
    int h,m,s;
    Time()
    {
        this.h=0;
        this.m=0;
        this.s=0;
    }
    Time(int h,int m,int s)
    {
        this.h=h;
        this.m=m;
        this.s=s;
    }
    void add(Time t1,Time t2)
    {
        this.h=t1.h+t2.h;
        this.m=t1.m+t2.m;
        this.s=t1.s+t2.s;
        if(s>=60)
        {
            m=m+s/60;
            s=s%60;
        }
        if(m>=60)
        {
            h=h+m/60;
            m=m%60;
        }
        System.out.println("Result "+h+":"+m+":"+s);
    }
}
public class TimeClass
{
    public static void main(String s[])
    {
        Scanner nobita=new Scanner(System.in);
        System.out.println("Enter Time1 (Hour:Minute:Second)");
        Time t1=new Time(nobita.nextInt(),nobita.nextInt(),nobita.nextInt());
        System.out.println("Enter Time2 (Hour:Minute:Second)");
        Time t2=new Time(nobita.nextInt(),nobita.nextInt(),nobita.nextInt());
        Time t3=new Time();
        t3.add(t1, t2);
    }   
}