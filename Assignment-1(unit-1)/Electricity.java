//Q-1 Electricity Bill 
import  java.util.Scanner;
public class Electricity{
    public static void main(String a[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Total Unit Of Electricity:");
        double u=sc.nextDouble();
        if(u<=100){System.err.println("Total Amount Of Bill:" + (5.00*u));}
        else if(u<=200){System.out.println("Total Amount Of Bill:" + ((5.00*100)+((u-100)*7.00)));}
        else{System.out.println("Total Amount Of Bill:" + ((5.00*100)+(100*7.00)+((u-200)*10.00)));}
    }
}