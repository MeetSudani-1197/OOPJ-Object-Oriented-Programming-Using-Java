class ClassThread extends Thread
{
    public void run()
    {
        for(int i=1;i<10;i++)
        {
            System.out.println("Class:"+i);
            
    try
    {
        sleep(1000);
    }
    catch(InterruptedException e)
    {
        System.out.println(e);
    }
        }
    
}
}
class RunnableInterface implements Runnable
{
    public void run()
    {
        for(int i=1;i<10;i++)
        {
            System.out.println("Interface:"+i);
            try
    {
        Thread.sleep(1000);
    }
    catch(InterruptedException e)
    {
        System.out.println(e);
    }
        }
    }
}
public class A1DemoMThread 
{
    public static void main(String arg[])
    {
        ClassThread t=new ClassThread();
        RunnableInterface t1=new RunnableInterface();
        t.start();
        Thread t2=new Thread(t1);
        t2.start();
    }
}
