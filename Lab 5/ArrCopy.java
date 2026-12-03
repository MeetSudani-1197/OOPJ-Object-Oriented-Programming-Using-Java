import java.util.Scanner;
public class ArrCopy
{
    public static void main(String s[])
    {
        Scanner meet=new Scanner(System.in);
        System.out.println("Enter Size Of Array:");
        int size=meet.nextInt();
        int a[]=new int[size];
        int b[]=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.print("Enter Element Of Array:");
            a[i]=meet.nextInt();
        }
        for(int i=0;i<size;i++)
        {
            b[i]=a[i];
        }
        System.out.println("Array 1:");
        for(int i=0;i<size;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println("\nArray 2:");
        for(int i=0;i<size;i++)
        {
            System.out.print(b[i]+" ");
        }
    }
}