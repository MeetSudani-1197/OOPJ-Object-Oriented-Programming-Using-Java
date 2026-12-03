import java.util.Scanner;
public class ArrayAvg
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
        float Avg=avgArr(a);
        System.out.println("Avarage="+Avg);
    }
    public static float avgArr(int a[])
    {
        int size=a.length;
        int sum=0;
        for(int i=0;i<size;i++)
        {
            sum=sum+a[i];
        }
        float avg=sum/(float)size;
        return avg;
    }
}