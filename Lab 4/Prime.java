import java.util.Scanner;
public class Prime
{
    public static void main(String s[])
    {
        Scanner sardar=new Scanner(System.in);
        System.out.println("Enter An Integer Number:");
        int a=sardar.nextInt();
        boolean c=PR(a);
        if(c==true){System.out.println(a+" Is Prime Number");}
        else{System.out.println(a+" Is Not Prime Number");}
    }
    static boolean PR(int a)
    {
        int c=0;
        for(int i=2;i<a;i++)
        {
            if(a%i==0){c++;}
        }
        if(c==0){return true;}
        else{return false;}
    }
}