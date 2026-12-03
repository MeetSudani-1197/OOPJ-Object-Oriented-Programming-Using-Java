import java.util.Scanner;
class Innerarraycall
{
    int a[]={6,2,3,4,5};
    public void sumArr()
    {
        int i,sum=0;
        for(i=0;i<5;i++)
        {
            sum=sum+a[i];
        }
        System.out.println("Sum="+sum);
    }
    public void avgArr()
    {
        int i,sum=0;
        for(i=0;i<5;i++)
        {
            sum=sum+a[i];
        }
        System.out.println("Avrage="+(sum/5.0));
    }
    public void searchArr()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("\nEnter Element For Search:");
        int se=sc.nextInt();
        int i,c=0;
        for(i=0;i<5;i++)
        {
            if(a[i]==se){System.out.print("Founded At Index "+i);c++;}
        }
        if(c==0){System.out.println("Not Found");}
    }
    public void sortArr()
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
        System.out.print("Sorted Array:");
        for(i=0;i<5;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
    }

public class arraycall
{
    public static void main(String s[])
    {
        Innerarraycall obj=new Innerarraycall();
        obj.sumArr();
        obj.avgArr();
        obj.sortArr();
        obj.searchArr();
    }
}
