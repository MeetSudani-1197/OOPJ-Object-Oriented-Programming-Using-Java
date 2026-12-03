interface Playable
{
    void play();
}
class Football implements Playable
{
    public void play()
    {
        System.out.println("Football Is Game");
    }
}
class Volleyball implements Playable
{
    public void play()
    {
        System.out.println("Volleyball Is Game");
    }
}
class Basketball implements Playable
{
    public void play()
    {
        System.out.println("Basketball Is Game");
    }
}
public class Game 
{
    public static void main(String arg[])
    {
        Football f=new Football();
        Volleyball v=new Volleyball();
        Basketball b=new Basketball();
        f.play();
        v.play();
        b.play();
    }   
}