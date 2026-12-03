import java.util.Scanner;
class Student
{
    int idNo;
    int noOfSub;
    int[] subCode;
    int[] subCredit;
    String[] grade;
    double spi;
    Student(int idNo,int noOfSub,int[] subCode,int[] subCredit,String[] grade)
    {
        this.idNo=idNo;
        this.noOfSub=noOfSub;
        this.subCode=subCode;
        this.subCredit=subCredit;
        this.grade=grade;
        this.spi=CalculateSpi();
    }
    double CalculateSpi()
    {
        int credit=0;
        int weightedSum=0;
        for(int i=0;i<noOfSub;i++)
        {
            int gp=GradeToPoint(grade[i]);
            weightedSum+=subCredit[i]*gp;
            credit+=subCredit[i];
        }
        if(credit==0){return 0;}
        else{return weightedSum/(double)credit;}
    }
    int GradeToPoint(String g)
    {
        switch (g) {
            case "A": case "a": return 10;
            case "B": case "b": return 8;
            case "C": case "c": return 6;
            case "D": case "d": return 4;
            case "E": case "e": return 2;
            case "F": case "f": return 0;
            default: return 0;
        }
    }
    void getter()
    {
        System.out.println("Student Id No.:"+idNo);
        System.out.println("Student Spi:"+spi);
        System.out.println("-------------------------");
    }
}
public class StudentData
{
    public static void main(String s[])
    {
        Scanner mini=new Scanner(System.in);
        System.out.print("Enter Number Of Student:");
        int n=mini.nextInt();
        System.out.println("-------------------------");
        Student[] std=new Student[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter Detailes Of Student:"+(i+1));
            System.out.print("Enter Id Number:");
            int id=mini.nextInt();
            System.out.print("Enter Number Of Subject:");
            int sub=mini.nextInt();
            System.out.println("");
            int[] code=new int[sub];
            int[] cre=new int[sub];
            String[] gr=new String[sub];
            for(int j=0;j<sub;j++)
            {
                System.out.print("Enter Subject Code:");

                code[j]=mini.nextInt();
                System.out.print("Enter Credit Of Subject("+code[j]+"):");
                cre[j]=mini.nextInt();
                System.out.print("Enter Obtain Grade In Subject("+code[j]+"):");
                gr[j]=mini.next();
                System.out.println("");
            }
            std[i]=new Student(id,sub,code,cre,gr);
            System.out.println("-------------------------");
        }
        System.out.println("-----Student Details-----");
        for(int i=0;i<n;i++)
        {
            std[i].getter();
        }
        mini.close();
    }
}
