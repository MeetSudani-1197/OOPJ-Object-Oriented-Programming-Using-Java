import java.util.Scanner;
class Volume
{
    double height,width,length;
    void setter(Scanner ms)
    {
        System.out.print("Enter Length Height And Width Of Cube:");
        length=ms.nextDouble();
        height=ms.nextDouble();
        width=ms.nextDouble();
    }
    void getter()
    {
        System.out.println("Volume Of Cube="+height*length*width);
    }
}
public class Cube 
{
    public static void main(String s[])
    {
        Scanner BMW=new Scanner(System.in);
        Volume c1=new Volume();
        Volume c2=new Volume();
        c1.setter(BMW);
        c2.setter(BMW);
        c1.getter();
        c2.getter();
    }
}