import java.util.Scanner;
public class Leap
{
    public static void main(String s[])
    {
        Scanner ferrari=new Scanner(System.in);
        System.out.println("Enter Your Year:");
        int a=ferrari.nextInt();
        LP(a);
    }
    static void LP(int a)
    {
        if((a%4==0 && a%100!=0)||(a%400==0)){System.out.println("Year Is A Leap Year");}
        else{System.out.println("Year Is Not A Leap Year");}
    }
}