import java.util.Scanner;
public class squarePattern 
{
    public static void main(String s[])
    {
        int i,j;
        for(i=1;i<=5;i++)
        {
            for(j=1;j<=5;j++)
            {   if(j==1||j==5||i==1||i==5)
                {
                    System.out.print("* ");
                }
                else{System.out.print("  ");}
            }
            System.out.print("\n");
        }
    }
}