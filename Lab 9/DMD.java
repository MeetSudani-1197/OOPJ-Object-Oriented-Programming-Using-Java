import java.util.Scanner;
import javax.swing.SizeRequirements;
class Book
{
    private String autherName="Meet Sudani";
}
class Book_Publication extends Book
{
    private String title="Marvel";
}
class Paper_Publication extends Book
{
    private String title="DC";
}
public class DMD 
{
    public static void main(String arg[])
    {
        Book b=new Book_Publication();
        Book p=new Paper_Publication();
        System.out.println("Auther:"+);
    }
}