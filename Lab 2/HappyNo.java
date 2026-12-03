import java.util.Scanner;
class HappyNo{
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number:");
        int a=sc.nextInt();
        while(a/10!=0)
        {
            int sum=0;
            while(a!=0)
            {
                sum=sum+((a%10)*(a%10));
                a=a/10;
            }
            a=sum;
        }
        if(a==1||a==7){System.out.println("Number Is Happy Number");}
        else{System.out.println("Number Is Not Happy Number");}
    }
}