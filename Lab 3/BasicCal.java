import java.util.Scanner;
public class BasicCal 
{
    public static void main(String s[])
    {
        System.out.println("Perform Operation:");

        Scanner gen=new Scanner(System.in);
        System.out.println("Enter A");
        double a=gen.nextDouble();
        System.out.println("Enter Sign");
        char c=gen.next().charAt(0);
        System.out.println("Enter B");
        double b=gen.nextDouble();
        switch(c){
            case '+':
            System.out.println(a+b);
            break;
            case '-':
                System.out.println(a-b);
                break;
            case '/':
                System.out.println(a/b);
                break;
            case '%':
                System.out.println(a%b);
                break;
        }
    }
}