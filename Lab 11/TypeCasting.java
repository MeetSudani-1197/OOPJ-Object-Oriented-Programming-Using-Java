interface Transport
{
    void deliver();
}
abstract class Animal
{

}
class Tiger extends Animal
{

}
class Deer extends Animal
{

}
class Camel extends Animal implements Transport
{
    public void deliver()
    {
        System.out.println("Camel Transported");
    }
}
class Donkey extends Animal implements Transport
{
    public void deliver()
    {
        System.out.println("Donkey Transported");
    }
}
public class TypeCasting
{
    public static void main(String arg[])
    {
        Animal A[]=new Animal[4];
        A[0]=new Tiger();
        A[1]=new Camel();
        A[2]=new Deer();
        A[3]=new Donkey();
        for(int i=0;i<4;i++)
        {
            if(A[i] instanceof Transport)
            {
                ((Transport)A[i]).deliver();
            }
        }
    }
}