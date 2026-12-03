import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WriteRead
{
    public static void main(String[] args)
    {
        try
        {
            FileOutputStream fout=new FileOutputStream("d.txt");
            String s="Hello\nHii\nTata Good Bye";
            fout.write(s.getBytes());
            fout.close();
            FileInputStream fin=new FileInputStream("d.txt");
            int i=0;
            
            while((i=fin.read()) != -1)
            {
                System.out.print((char)i);
            }
            fin.close();
        }    
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}