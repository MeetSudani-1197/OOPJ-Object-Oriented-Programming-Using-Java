class Odd extends Thread
{
    public void run()
    {
        for(int i=1;i<20;i++)
        {
            if(i%2!=0){System.out.println(i);}
            try
            {
                sleep(1000);
            } catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
class Even extends Thread
{
    public void run()
    {
        for(int i=1;i<20;i++)
        {
            if(i%2==0){System.out.println(i);}
            try
            {
                sleep(500);
            } catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
public class OddEven
{
    public static void main(String arg[])
    {
        Odd o=new Odd();
        Even e=new Even();
        o.start();
        e.start();
    }
}