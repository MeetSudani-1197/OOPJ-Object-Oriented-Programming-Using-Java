import java.util.Scanner;
class BankAccount
{
    static String bname;
    static double intrest;
    int acNo;
    double bal;
    static void setter(Scanner sunio)
    {
        System.out.print("Enter Bank Name:");
        bname=sunio.nextLine();
        System.out.print("Enter Intrest Rate:");
        intrest=sunio.nextDouble();
    }
    BankAccount(Scanner dekisugi)
    {
        System.out.println("Enter Account Number:");
        acNo=dekisugi.nextInt();
        System.out.println("Enter Balance:");
        bal=dekisugi.nextDouble();
        System.out.print("\n");
    }
    void getter()
    {
        System.out.println("Bank Name:"+bname);
        System.out.println("Intrest Rate:"+intrest);
        System.out.println("Account Number:"+acNo);
        System.out.println("Balance:"+bal);
        System.out.println("\n");
    }
}
public class BankData
{
    public static void main(String s[])
    {
        Scanner gian=new Scanner(System.in);
        BankAccount.setter(gian);
        BankAccount c1=new BankAccount(gian);
        BankAccount c2=new BankAccount(gian);
        BankAccount c3=new BankAccount(gian);
        c1.getter();
        c2.getter();
        c3.getter();
    }
}