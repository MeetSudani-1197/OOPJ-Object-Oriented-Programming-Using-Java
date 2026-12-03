import java.util.Scanner;
public class stringPattern 
{
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter A String:");
        String a=sc.next();
        int size=a.length();
        for(int i=0;i<size;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print(a.charAt(j));
            }
            System.out.print("\n");
        }
    }
}