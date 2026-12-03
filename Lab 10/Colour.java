abstract class Vegetable
{
    String vegetableColor;
    abstract public String toString();
}

class Potato extends Vegetable
{
    Potato() {
        super.vegetableColor = "Yellow";
    }
    @Override
    public String toString()
    {
        return "Vegetable:Potato \nVagetable Colour:"+vegetableColor;
    }
    
}
class Brinjal extends Vegetable
{
    Brinjal() {
        super.vegetableColor = "Violate";
    }
    @Override
    public String toString()
    {
        return "Vegetable:Brinjal \nVagetable Colour:"+vegetableColor;
    }
}
class Tomato extends Vegetable
{
    Tomato() {
        super.vegetableColor = "Red";
    }
    @Override
    public String toString()
    {
        return "Vegetable:Tomato \nVagetable Colour:"+vegetableColor;
    }
}
public class Colour 
{
    public static void main(String s[])
    {
        Vegetable p = new Potato();
        Vegetable t = new Tomato();
        Vegetable b = new Brinjal();

        System.out.println(p);
        System.out.println(t);
        System.out.println(b);
    }   
}