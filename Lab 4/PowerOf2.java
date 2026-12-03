import java.util.Scanner;
public class PowerOf2
{
    public static void main(String s[])
    {
        Scanner IIT=new Scanner(System.in);
        System.out.println("Enter A Number");
        int a=IIT.nextInt();
        boolean b=PO(a);
        if(b){System.out.println("Number Is Power Of 2");}
        else{System.out.println("Number Is Not Power Of 2");}
    }
    public static boolean PO(int a)
    {
        //int i=0,temp=a,sum=1;
        // while(a!=1)
        // {
        //     sum=sum*2;
        //     a=a/2;
        // }
        // if(sum==temp){return true;}
        // else{return false;}


        //int i=0,temp=a,sum=1;
        // while(a!=1)
        // {
        //     sum=sum*2;
        //     a=a>>>1;
        // }
        // if(sum==temp){return true;}
        // else{return false;}

        int x=a-1;
        if((x&a)==0){return true;}
        else{return false;}
    }
}