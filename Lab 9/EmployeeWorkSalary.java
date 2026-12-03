class Employee
{
    private double salary;
    public Employee(double salary) 
    {
        this.salary = salary;
    }
    public void work() 
    {
        System.out.println("Employee Is Working");
    }
    public double getSalary() 
    {
        return salary;
    }
}
class HRManager extends Employee 
{
    public HRManager(double salary) 
    {
        super(salary);
    }
    @Override
    public void work() 
    {
        System.out.println("HR Manager Is Managing HR Tasks");
    }
    public void addEmployee() 
    {
        System.out.println("HR Manager Is Adding A New Employee");
    }
}
public class EmployeeWorkSalary
{
    public static void main(String[] args)
    {
        Employee emp = new Employee(50000);
        emp.work();
        System.out.println("Employee Salary: " + emp.getSalary());
        HRManager hr = new HRManager(70000);
        hr.work();
        System.out.println("HR Manager Salary: " + hr.getSalary());
        hr.addEmployee();
    }
}