import java.util.Scanner;
public class ExceThro 
{
    public static void main(String arg[])
    {
        Scanner Hers=new Scanner(System.in);
        int num1,num2;
        System.out.println("Enter Two Number:");
        try
        {
            num1=Integer.parseInt(Hers.next());
            num2=Integer.parseInt(Hers.next());
            if(num2==0)
            {
                throw new ArithmeticException("divide 0 nahi ");
            }
            System.out.println(num1/num2);
        } 
        catch(NumberFormatException e) 
        {
            System.out.println(e);
        }
        finally
        {
            Hers.close();
        }
    }   
}