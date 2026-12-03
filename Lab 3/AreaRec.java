import java.util.Scanner;
public class AreaRec{
    public static void main(String a[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Length And Width Of Rectengle:");
        double l=sc.nextDouble();
        double b=sc.nextDouble();
        System.out.println("Area="+l*b);
    }
}