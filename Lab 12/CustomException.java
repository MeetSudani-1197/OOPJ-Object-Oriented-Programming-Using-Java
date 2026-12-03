import java.util.Scanner;
class Bhool extends Exception
{
    Bhool()
    {
        super("Paisa Nathi Reta Kaydha Pachhi");
    }
}
class Bank
{
    double bal=1000;
    void Diposite(double amt)
    {
        this.bal=this.bal+amt;
        System.out.println("Balance After Deposite:"+bal);
    }
    void Withdraw(double amt) throws Bhool
    {
        if(bal-amt<1000)
        {
            throw new Bhool();
        }
        else
        {
            this.bal=this.bal-amt;
        }
        System.out.println("Balance After Withdraw:"+bal);
    }
}
public class CustomException
{
    public static void main(String[] args)
    {
        Scanner DU=new Scanner(System.in);
        Bank b=new Bank();
        System.out.println("Enter 1 for Deposite And 2 for Withdraw");
        int c=DU.nextInt();
        if(c==1)
            {
                System.out.println("Enter Amount For Deposite:");
                b.Diposite(DU.nextDouble());
            }
        else
            {
                try
                {
                    System.out.println("Enter Amount For Withdraw:");
                    b.Withdraw(DU.nextDouble());
                }
                catch(Bhool f)
                {
                    System.out.println(f);
                }
            } 
        DU.close();
    }
}