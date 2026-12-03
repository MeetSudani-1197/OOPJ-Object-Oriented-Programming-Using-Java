//Sudani Meet(25010101243)
import java.util.Scanner;
public class Assingment3 
{
    public static void main(String s[])
    {
        Scanner meet=new Scanner(System.in);
        System.out.println("Enter Size Of Array:");
        int size=meet.nextInt();
        int a[]=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.print("Enter Element Of Array:");
            a[i]=meet.nextInt();
        }
        for(int i=0;i<size;i++)
        {
            System.out.print(a[i]+" ");
        }
        Assingment3 sudani=new Assingment3();
        int Sum=sudani.sumArr(a);
        int Multi=sudani.multiplyArr(a);
        int rev[]=sudani.reverseArr(a);
        float Avg=sudani.averageArr(a);
        int Larg=sudani.largeElement(a);
        int Small=sudani.SmallElement(a);
        System.out.println("\nSum="+Sum+"\nMulti="+Multi+"\nAvg="+Avg+"\nLarg="+Larg+"\nSmall="+Small);
        System.out.print("Rev Array:");
        for(int i=0;i<size;i++)
        {
            System.out.print(rev[i]+" ");
        }
        int sho[]=sudani.sort(a);
        System.out.println("\nShorted Array:");
        for(int i=0;i<size;i++)
        {
            System.out.print(sho[i]+" ");
        }

    }
    public int sumArr(int a[])
    {
        int size=a.length;
        int sum=0;
        for(int i=0;i<size;i++)
        {
            sum=sum+a[i];
        }
        return sum;
    }
    public int multiplyArr(int a[])
    {
        int size=a.length;
        int mult=1;
        for(int i=0;i<size;i++)
        {
            mult=mult*a[i];
        }
        return mult;
    }
    public int[] reverseArr(int a[])
    {
        int size=a.length;
        int i;
        for(i=0;i<(size/2);i++)
        {
            int temp=a[i];
            a[i]=a[size-i-1];
            a[size-i-1]=temp;
        }
        return a;
    }
    public float averageArr(int a[])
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
    public int largeElement(int a[])
    {
        int size=a.length;
        int max=a[0];
        for(int i=0;i<size;i++)
        {
            if(max<a[i]){max=a[i];}
        }
        return max;
    }
    public int SmallElement(int a[])
    {
        int size=a.length;
        int min=a[0];
        for(int i=0;i<size;i++)
        {
            if(min>a[i]){min=a[i];}
        }
        return min;
    }
    public int[] sort(int a[])
    {
        int size=a.length;
        int i,j;
        for(i=0;i<(size-1);i++)
        {
            for(j=0;j<(size-1-i);j++)
            {
                if(a[j]>a[j+1])
                {
                    int flag=a[j];
                    a[j]=a[j+1];
                    a[j+1]=flag;
                }
            }
        }
        return a;
        
    }
}