import java.util.Scanner;
class Q5
{
    String s;
    void setter(String ss)
    {
        s=ss;
    }
    void getter()
    {
        System.out.println("String Length:"+s.length());
        for(int i=s.length()/2;i<s.length();i++)
        {
            System.out.print(s.charAt(i));
        }
    }

}
public class HalfString
{
    public static void main(String s[])
    {
        Scanner mms=new Scanner(System.in);
        System.out.print("Enter String:");
        Q5 a=new Q5();
        a.setter(mms.nextLine());
        a.getter();
    }
}