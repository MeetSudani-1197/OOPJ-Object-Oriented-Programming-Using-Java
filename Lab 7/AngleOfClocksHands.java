import java.util.Scanner;
class Angle
{
    double h,m;
    void setter(double h,double m)
    {
        this.h=h;
        this.m=m;
    }
    void calc()
    {   
        if(h==12){h=0;}
        double hangle=h*30+m*0.5;
        double mangle=m*6;
        double angle=Math.abs(mangle-hangle);
        angle=Math.min(angle,360-angle);
        System.out.print("Angle="+angle);
    }
}
public class AngleOfClocksHands 
{
    public static void main(String s[])
    {
        Scanner loq=new Scanner(System.in);
        System.out.print("Enter Time Hour And Min:");
        Angle a1=new Angle();
        a1.setter(loq.nextDouble(),loq.nextDouble());
        a1.calc();
    }
}