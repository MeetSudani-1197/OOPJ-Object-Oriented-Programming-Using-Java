//Q-3 Shopping Bill
import java.util.Scanner;
public class ShoppingBill{
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Texeble Amount Of Bill");
        int a=sc.nextInt();
        if(a>=5000){System.out.println("Total Payable Amount:"+ ((a-(a*0.2))+(a-(a*0.2))*0.05));}
        else if(a>=3000){System.out.println("Total Payable Amount:"+ ((a-(a*0.1))+(a-(a*0.1))*0.05));}
        else{System.out.println("Total Payable Amount:"+ (a+(a*0.05)));}
    }
} 