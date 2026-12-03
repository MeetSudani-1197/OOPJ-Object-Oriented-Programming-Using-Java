// Assignment 4(unit-1) Meet S Sudani(25010101243)
import java.util.Scanner;
class InnerBankAc
{
    int acNo;
    double bal;
    private int pin;
    void setter(int a,double b,int p)
    {
        acNo=a;
        bal=b;
        pin=p;
    }
     void getter(int ac,int p)
     {
        if(ac==acNo){
            if(p==pin){System.out.println("Account Balance="+bal);}
            else{System.out.println("Invalid Pin");
        }
    }
}
public class BankAc 
{
    public static void main(String s[])
    {
        Scanner ms=new Scanner(System.in);// for more than 3 account we can use array and loop
        InnerBankAc a1=new InnerBankAc();
        InnerBankAc a2=new InnerBankAc();
        System.out.println("Enter Account No,Balance And Pin:");
        a1.setter(ms.nextInt(),ms.nextDouble() , ms.nextInt());
        System.out.println("Enter Account No,Balance And Pin:");
        a2.setter(ms.nextInt(),ms.nextDouble() , ms.nextInt());
        System.out.println("Enter Account No And Pin For Check Balance:");
        int ac=ms.nextInt();
        int p=ms
        .nextInt();
        a1.getter(ac,p);// for match the account no. and pin more than 3 account we can use array and loop
        a2.getter(ac,p);
    }
}
