import java.util.Scanner;
class Student
{
    String name;
    int rollNo;
    double spi;
    String course;
    void setter(Scanner meet)
    {
        System.out.println("Enter Student Information:(name rollno spi course)");
        name=meet.nextLine();
        rollNo=meet.nextInt();
        spi=meet.nextDouble();
        meet.nextLine();
        course=meet.nextLine();
    }
    void getter()
    {
        System.out.println("Student Name:"+name+"\nRoll Number:"+rollNo+"\nSPI="+spi+"\nCourse="+course);
    }
}
public class StudentImfo
{
    public static void main(String s[])
    {
        Scanner meet=new Scanner(System.in);
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        
        s1.setter(meet);
        s2.setter(meet);
        s3.setter(meet);
        s1.getter();
        s2.getter();
        s3.getter();
    }
}