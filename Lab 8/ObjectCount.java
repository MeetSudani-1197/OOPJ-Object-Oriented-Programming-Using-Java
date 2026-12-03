class Count
{
    static int count=0;
    // void nakami()
    // {
    //     count++;
    // }

    Count()
    {
        count++;
    }
}
public class ObjectCount 
{
    public static void main(String s[])
    {
        Count s1=new Count();
        // s1.nakami();
        // s1.nakami();
        // s1.nakami();
        // s1.nakami();
        // s1.nakami();
        // s1.nakami();
        Count s2=new Count();

        System.out.println("Count="+Count.count);
    }   
}