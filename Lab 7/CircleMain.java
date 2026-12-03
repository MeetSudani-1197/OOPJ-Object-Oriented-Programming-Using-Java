import java.util.Scanner;
class Circle
{
    double rad;
    Circle(double rad)
    {
        this.rad=rad;
    }
    void area()
    {
        double area=Math.PI*rad*rad;
        System.out.println("Area Of Circle="+area);
    }

}
public class CircleMain 
{
    public static void main(String s[])
    {
        Scanner marwadi=new Scanner(System.in);
        System.out.print("Enter The Radius Of Circle:");
        Circle c1=new Circle(marwadi.nextDouble());
        c1.area();
    }
}