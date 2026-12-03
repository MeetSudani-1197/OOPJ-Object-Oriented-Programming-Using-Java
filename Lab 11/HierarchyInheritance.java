interface Car
{
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}
class Tesla implements Car
{
    public void moveForward()
    {
        System.out.println("Tesla Move Forward");
    }
    public void moveBackward()
    {
        System.out.println("Tesla Move Backward");
    }
    public void moveLeft()
    {
        System.out.println("Tesla Move Left");
    }
    public void moveRight()
    {
        System.out.println("Tesla Move Right");
    }
    public void applyBreak()
    {
        System.out.println("Tesla Apply Break");
    }
}
class Ferrari implements Car
{
    public void moveForward()
    {
        System.out.println("Ferrari Move Forward");
    }
    public void moveBackward()
    {
        System.out.println("Ferrari Move Backward");
    }
    public void moveLeft()
    {
        System.out.println("Ferrari Move Left");
    }
    public void moveRight()
    {
        System.out.println("Ferrari Move Right");
    }
    public void applyBreak()
    {
        System.out.println("Ferrari Apply Break");
    }
}
public class HierarchyInheritance 
{
    public static void main(String arg[])
    {
        Tesla t=new Tesla();
        Ferrari f=new Ferrari();
        t.moveForward();
        t.moveBackward();
        t.moveRight();
        t.moveLeft();
        t.applyBreak();
        f.moveForward();
        f.moveBackward();
        f.moveRight();
        f.moveLeft();
        f.applyBreak();
    }   
}
