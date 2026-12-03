import java.util.Scanner;
public class Palindrome
{
    public static void main(String s[])
    {
        Scanner BMW=new Scanner(System.in);
        System.out.println("Enter Your Number:");
        int a=BMW.nextInt();
        Pal(a);
    }
    static void Pal(int a)
    {
        int temp=a;
        int sum=0;
        while(a!=0)
        {
            sum=(sum*10)+(a%10);
            a=a/10;
        }
        if(sum==temp){System.out.println(temp+" Is Palindrome Number");}
        else{System.out.println(temp+" Is Not Palindrome Number");}
    }
}