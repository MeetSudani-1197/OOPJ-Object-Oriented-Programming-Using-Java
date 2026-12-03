import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

class Student
{
    String name;
    int rollNo;
    int mark;
    Student(String name,int rollNo,int mark)
    {
        this.name=name;
        this.rollNo=rollNo;
        this.mark=mark;
    }
    public String toString()
    {
        return "Name:"+name+"\n"+"Roll No:"+rollNo+"\n"+"Mark:"+mark;
    }
}
public class StudentManagment 
{
    public static void Write(Student s)
    {
        try
        {
            BufferedWriter bw=new BufferedWriter(new FileWriter("Student.txt"));
            bw.write(s.toString());
            bw.newLine();
            bw.close();
            System.out.println("Successfully Added!");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    public static void Read()
    {
        try
        {
            BufferedReader br=new BufferedReader(new FileReader("Student.txt"));
            String line;
            while((line=br.readLine())!=null)
            {
                System.out.println(line);
            }
            br.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        for(int i=0;;i++)
            {
                System.out.print("Enter Student Name:");
                String n=sc.nextLine();
                System.out.print("Enter Student Roll No:");
                int r=sc.nextInt();
                System.out.print("Enter Student Mark:");
                int m=sc.nextInt();
                Student s=new Student(n, r, m);
                Write(s);
                System.out.println("For Enter More Student Detail Enter 2 For Exit Enter 1:");
                int j=sc.nextInt();
                if(j==1)
                {
                    break;
                }
            } 
        Read();  
    }    
}
