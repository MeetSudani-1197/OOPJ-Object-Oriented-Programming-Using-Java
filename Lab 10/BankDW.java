import java.util.Scanner;
abstract class BankAccount
{
    double bal;
    abstract void deposit();
    abstract void withdraw();
}
class SavingAcc extends BankAccount
{   
    Scanner vf=new Scanner(System.in);
    SavingAcc(double bal)
    {
    super.bal=bal;
    }
    @Override
    void deposit()
    {
        System.out.println("Enter Amount For Deposit:");
        super.bal+=vf.nextDouble();
        System.out.println("Balance After Deposit:"+bal);
    }
    @Override
    void withdraw()
    {
        System.out.println("Enter Amount For Withdraw:");
        double w=vf.nextDouble();
        if(bal-w<5000)
        {
            System.out.println("Not Sufficient Balance Will Remain After Withdraw");
        }
        else
        {
            bal-=w;
            System.out.println("Remain Balance After Withdraw:"+bal);
        }
    }
}
class CurrentAcc extends BankAccount
{   
    Scanner vf=new Scanner(System.in);
    CurrentAcc(double bal)
    {
    super.bal=bal;
    }
    @Override
    void deposit()
    {
        System.out.println("Enter Amount For Deposit:");
        super.bal+=vf.nextDouble();
        System.out.println("Balance After Deposit"+bal);
    }
    @Override
    void withdraw()
    {
        System.out.println("Enter Amount For Withdraw:");
        double w=vf.nextDouble();
        if(bal-w<0)
        {
            System.out.println("Not Sufficient Balance Will Remain After Withdraw");
        }
        else
        {
            bal-=w;
            System.out.println("Remain Balance After Withdraw:"+bal);
        }
    }
}
public class BankDW
{
    public static void main(String arg[])
    {
        Scanner vf=new Scanner(System.in);
        BankAccount a;
        int type;
        System.out.println("Enter Type(1:For Saving And 2:For Current)");
        type=vf.nextInt();
        System.out.println("Enter Initial Balance:");
        if(type==1){a=new SavingAcc(vf.nextDouble());}
        else{a=new CurrentAcc(vf.nextDouble());}
        a.deposit();
        a.withdraw();
        vf.close();
    }
}