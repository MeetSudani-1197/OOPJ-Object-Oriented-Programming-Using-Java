public class AAException
{
    public static void main(String arg[])
    {
        //int a=10,b=0;
        int arr[]=new int[7];
        try
        {
        //    int div=a/b;
            System.out.println(arr[7]);
        }
        catch(ArithmeticException e)
        {
            System.out.println(e);
        }
        catch(ArrayIndexOutOfBoundsException es)
        {
            System.out.println(es);
        }
    }
}