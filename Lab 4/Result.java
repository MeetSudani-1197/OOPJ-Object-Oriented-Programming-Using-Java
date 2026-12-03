import java.util.Scanner;
public class Result
{
    public static void main(String s[])
    {
        Scanner meet=new Scanner(System.in);
        System.out.println("Enter Your Five Subject Marks One By One:");
        int m1=meet.nextInt();
        int m2=meet.nextInt();
        int m3=meet.nextInt();
        int m4=meet.nextInt();
        int m5=meet.nextInt();
        float per=(m1+m2+m3+m4+m5)/5.0f;
        Re(per);
    }
    static void Re(float per)
    {
    if(per>=60){System.out.println("Pass With First Division By "+per+"%");}
        else if(per>=50){System.out.println("Pass With Second Division By "+per+"%");}
        else if(per>=40){System.out.println("Pass With Third Division By "+per+"%");}
        else {System.out.println("Fail With "+per+"%");}
    }
}
