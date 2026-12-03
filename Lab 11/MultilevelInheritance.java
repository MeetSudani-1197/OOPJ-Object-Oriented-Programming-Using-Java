interface A
{
    int a=7;
    void methA();
}
interface A1 extends A 
{
    int b=1;
    void methA1();
}
interface A2 extends A
{
    int c=2;
    void methA2();
}
interface A12 extends A1,A2
{
    int d=3;
    void methA12();
}
class B implements A12
{
    public void methA()
    {
        System.out.println("methA:a:"+a);
    }
    public void methA1()
    {
        System.out.println("methA1:b:"+b);
    }
    public void methA2()
    {
        System.out.println("methA2:c:"+c);
    }
    public void methA12()
    {
        System.out.println("methA12:d:"+d);
    }
}
public class MultilevelInheritance 
{
    public static void main(String arg[])
    {
        B s=new B();
        s.methA();
        s.methA1();
        s.methA2();
        s.methA12();
    }  
}
