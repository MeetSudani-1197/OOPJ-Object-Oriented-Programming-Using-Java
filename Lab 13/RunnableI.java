class PrintGM implements Runnable
{
    public void run()
    {
        while (true)
        {
            System.out.println("Good Morning");
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }   
        }
    }
}
class PrintGA implements Runnable
{
    public void run()
    {
        while (true)
        {
            System.out.println("Good Afternoon");
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }   
        }
    }
}
public class RunnableI
{
    public static void main(String arg[])
    {
        Thread t1= new Thread(new PrintGM());
        Thread t2= new Thread(new PrintGA());
        t1.start();
        t2.start();
    }    
}