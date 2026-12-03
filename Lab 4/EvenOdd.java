import java.util.Scanner;
public class EvenOdd
{
    public static void main(String s[])
    {
        Scanner master=new Scanner(System.in);
        System.out.println("Enter A Number:");
        int a=master.nextInt();
        EvenOdd gen=new EvenOdd();
        boolean c=gen.EO(a);
        if(a%2==0){System.out.println(a+" Is An Even Number");}
        else{System.out.println(a+" Is An Odd Number");}
    }
    boolean EO(int a)
    {
        // if((a & 1)!= 1){return true;}
        // else {return false;}
        int x,y;
        x=a/2;
        y=x*2;
        if(x==y){return true;}
        else{return false;}
    }

}
