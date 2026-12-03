import java.util.Scanner;
public class MaxNo
{
    public static void main(String s[])
    {
        Scanner modi=new Scanner(System.in);
        System.out.println("Enter Three Number:");
        int a=modi.nextInt();
        int b=modi.nextInt();
        int c=modi.nextInt();
        int max=max(a,b,c);
        System.out.println(max+" Is Maximum In Given Three Number");
    }
    static int max(int a,int b,int c)
    {
        int max=(a>b)?((a>c)?a:c):((b>c)?b:c);
        return max;
    }
}