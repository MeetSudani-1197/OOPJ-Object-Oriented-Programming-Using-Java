import java.util.Scanner;
class Area
{
    double r;
    static double PI=3.14159;
    Area(double r)
    {
        this.r=r;
    }
    void calculateArea()
    {
        System.out.print("Area:"+r*r*PI);
    }
}
public class Circle
{
    public static void main(String s[])
    {
        Scanner phantom=new Scanner(System.in);
        System.out.print("Enter Radius Of Circle:");
        Area a=new Area(phantom.nextDouble());
        a.calculateArea();
    }
}