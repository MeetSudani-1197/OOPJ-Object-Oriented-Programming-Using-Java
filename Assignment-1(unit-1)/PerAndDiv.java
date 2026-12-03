// Q-2 Percentege And Division
import java.util.Scanner;
public class PerAndDiv{
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Mark Of Three Subject One By One:");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        double per=(m1+m2+m3)/3.0d;
        if(m1<40||m2<40||m3<40){System.out.println("Percentage:"+per+" Division:F");}
        else
        {
            if(per>=90){System.out.println("Percentage:"+per+" Division:A++");}
        else if(per>=80){System.out.println("Percentage:"+per+" Division:A+");}
        else if(per>=70){System.out.println("Percentage:"+per+" Division:A");}
        else if(per>=60){System.out.println("Percentage:"+per+" Division:B+");}
        else if(per>=50){System.out.println("Percentage:"+per+" Division:B");}
        else if(per>=40){System.out.println("Percentage:"+per+" Division:P");}
        }
    }
}