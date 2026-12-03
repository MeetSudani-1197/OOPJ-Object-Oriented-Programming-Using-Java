class Super
{
    int x=7;
    Super()
    {
        System.out.println("Super Constructor:");
    }
    void mathSuper()
    {
        System.out.println("Super Method:");
    }
}
class ChildSuper extends Super
{
    ChildSuper()
    {
        super();
        super.mathSuper();
        System.out.println("Super Variable X:"+super.x);
    }
}
public class SuperDemo
{
    public static void main(String arg[])
    {
        ChildSuper c=new ChildSuper();
    }
}