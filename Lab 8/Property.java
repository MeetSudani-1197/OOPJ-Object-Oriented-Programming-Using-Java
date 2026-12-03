import java.util.Scanner;
class House
{
    private String address;
    private int numberOfRoom;
    private double area;
    double price;
    void setter(String address,int numberOfRoom,double area)
    {
        this.address=address;
        this.numberOfRoom=numberOfRoom;
        this.area=area;
    }
    void calculatPrice(int pPSqureMeter)
    {
        price=area*pPSqureMeter;
    }
    void getter()
    {
        System.out.println("Address:"+address+"\nNumber Of Room:"+numberOfRoom+"\nArea:"+area+"\nPrice:"+price);
    }
}
public class Property
{
    public static void main(String s[])
    {
        Scanner ghost=new Scanner(System.in);
        House h=new House();
        System.out.println("Enter Address,Number Of Room And Area Of House:");
        h.setter(ghost.nextLine(),ghost.nextInt(),ghost.nextDouble());
        System.out.println("Enter Price Of One Squre Meter:");
        h.calculatPrice(ghost.nextInt());
        h.getter();
    }
}