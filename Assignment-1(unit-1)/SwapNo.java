//Q-4 Swap Two Number Using Bitwise Xor Operator
import java.util.Scanner;
public class SwapNo
{
 public static void main(String s[])
 {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter A And B:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    System.out.println("A="+a+" B="+b);
    System.out.println("After Swapping");
    a=a^b;
    b=a^b;
    a=a^b;
    System.out.println("A="+a+" B="+b);
 }   
}