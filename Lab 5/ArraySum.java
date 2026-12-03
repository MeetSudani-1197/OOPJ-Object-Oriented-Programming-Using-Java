import java.util.Scanner;
public class ArraySum
{
    public static void main(String s[])
    {
        Scanner KGF=new Scanner(System.in);
        System.out.print("Enter Size Of Array:");
        int size=KGF.nextInt();
        int a[]=new int[size];
        int i;
        for(i=0;i<size;i++)
        {
            System.out.println("Enter Element Of Array:");
            a[i]=KGF.nextInt();
        }
        int Sum=sumArr(a);
        System.out.println("Sum="+Sum);
    }
    public static int sumArr(int a[])
    {
        int size=a.length;
        int sum=0;
        for(int i=0;i<size;i++)
        {
            sum=sum+a[i];
        }
        return sum;
    }
}