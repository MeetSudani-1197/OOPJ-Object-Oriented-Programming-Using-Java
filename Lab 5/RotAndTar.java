import java.util.Scanner;
public class RotAndTar
{
    public static void main(String s[])
    {
        Scanner nit=new Scanner(System.in);
        System.out.println("Enter A Size Of Array:");
        int size=nit.nextInt();
        int a[]=new int[size];
        System.out.println("Enter Shorted Array:");
        for(int i=0;i<size;i++)
        {
            System.out.println("Enter Element Of Array");
            a[i]=nit.nextInt();
        }
        System.out.println("Enter Poviet Index:");
        int p=nit.nextInt();
        rev(a,0,size-1);
        rev(a,0,size-p-1);
        rev(a,size-p,size-1);
        System.out.println("New Array");
        for(int i=0;i<size;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println("\nEnter Target:");
        int t=nit.nextInt();
        for(int i=0;i<size;i++)
        {
            if(t==a[i]){System.out.println("At Index:"+i);}
        }
    }
    public static void rev(int a[],int s,int e)
    {
        int i;
        int c[]=new int[a.length];
        for( i=0;i<a.length;i++)
        {
            c[i]=a[i];
        }
        for(i=0;i<=(e-s);i++)
        {
            a[s+i]=c[e-i];
        }
        
    }
}