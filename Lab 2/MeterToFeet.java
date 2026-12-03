import java.util.Scanner;
class MeterToFeet
{
    public static void main(String a[])
    {
        System.out.println("Enter Meter");
        Scanner m=new Scanner(System.in);
        double i=m.nextInt();
        double f=i*3.33;
        System.out.println("Feet="+f);
    }
}