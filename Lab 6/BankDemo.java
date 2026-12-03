import java.util.Scanner;
class Account
{
    int AcNo;
    String AcTy;
    double Bal;
    void setter(Scanner trump)
    {
        System.out.print("Enter Account Number:");
        AcNo=trump.nextInt();
        System.out.print("Enter Account Type:");
        AcTy=trump.next();
        System.out.print("Enter Balance:");
        Bal=trump.nextDouble();
    }
    void getter()
    {
        System.out.println("Account Number:"+AcNo+"\nAccount Type:"+AcTy+"\nBalance"+Bal);
    }
}
public class BankDemo
{
    public static void main(String s[])
    {
        Scanner modi=new Scanner(System.in);
        Account s1=new Account();
        Account s2=new Account();
        Account s3=new Account();
        s1.setter(modi);
        s2.setter(modi);
        s3.setter(modi);
        System.out.print("\n\n");
        s1.getter();
        s1.getter();
        s1.getter();
    }
}