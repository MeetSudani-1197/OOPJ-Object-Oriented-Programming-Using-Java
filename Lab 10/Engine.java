import java.util.Scanner;
abstract class Vehicle
{
    String engMode;
    abstract String StartEng();
    abstract String StopEng();
}
class Car extends Vehicle
{   
    String StartEng()
    {
        super.engMode="Start";
        return "Vehicle:Car\nEngine"+engMode;
    }
    String StopEng()
    {
        super.engMode="Stop";
        return "Vehicle:Car\nEngine"+engMode;
    }
}
class Motorcycle extends Vehicle
{
    String StartEng()
    {
        super.engMode="Start";
        return "Vehicle:Motorcycle\nEngine"+engMode;
    }
    String StopEng()
    {
        super.engMode="Stop";
        return "Vehicle:Motorcycle\nEngine"+engMode;
    }
}

public class Engine 
{
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        Vehicle V;
        System.out.println("Enter Vehicle Car Or Motorcycle");
        String vehicle=sc.next();
        if(vehicle.equals("Car")||vehicle.equals("car"))
        {
            V=new Car();
            System.out.println("Enter Engine Mode");
            String en
        }
    }

}