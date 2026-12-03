import java.util.Scanner;
public class TempCon{
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 (For F to C) Or Enter 2 (For C To F)");
        int a=sc.nextInt();
        if(a==1)
        {
            System.out.println("Enter Temparature In Fahrenheit:");
            double f=sc.nextDouble();
            double c=(f-32)*(5.0/9);
            System.out.println("Temp. In Celsius="+ c +"C");
        }
        if(a==2)
            {
            System.out.println("Enter Temparature In Celsius:");
            double c=sc.nextDouble();
            double f=(c*(9/5.0))+32;
            System.out.println("Temp. In Celsius="+ f + "F");
        }
        else{System.out.println("Enter Valid Number:");}
    }
}