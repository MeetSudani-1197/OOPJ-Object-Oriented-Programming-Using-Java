import java.util.Scanner;
public class Larg{
    public static void main(String s[])
    {
        Scanner gen=new Scanner(System.in);
        System.out.println("Enter Three Number");
        int a=gen.nextInt();
        int b=gen.nextInt();
        int c=gen.nextInt();
        int max=a;
        max= a>b?a:b;
        max= max>c?max:c;
        System.out.println("Largest Number="+ max);
    }
}