import java.util.Scanner;
class Employee
{
    String Name;
    String JobTitel;
    double Salary;
    void setter(Scanner AnandibenP)
    {
        System.out.print("Enter Employee Name:");
        Name=AnandibenP.nextLine();
        System.out.print("Enter Job Title:");
        JobTitel=AnandibenP.nextLine();
        System.out.print("Enter Salary");
        Salary=AnandibenP.nextDouble();
    }
    void UpS(Double ns)
    {
        Salary=ns;
        System.out.println("Updated Salary:"+Salary);
    }
    void CalS(Scanner rupala)
    {
        System.out.print("Enter Bonus:");
        Salary=Salary+rupala.nextInt();
        System.out.print("New Salary:"+Salary);
    }
}
public class Pagar
{
    public static void main(String s[])
    {
        Scanner VijayR=new Scanner(System.in);
        Employee e=new Employee();
        e.setter(VijayR);
        System.out.print("Enter Updated Salary:");
        e.UpS(VijayR.nextDouble());
        e.CalS(VijayR);
    }
}