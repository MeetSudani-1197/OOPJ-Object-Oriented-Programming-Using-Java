public class Prime3D
{
    public static void main(String s[])
    {
        Pri();
    }
    static void Pri()
    {
        int n,i=0;
        for(n=100;n<=1000;n++)
        {
            int c=0;
            for(i=2;i<n;i++)
            {
                if(n%i==0){c++;}
            }
            if(c==0){System.out.print(n+",");}
        }
        System.out.print("Are 3 Digits Prime Numbers.");
    }
}