import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class Replace
{
    public static void main(String arg[])
    {
        try
        {
            FileReader f1=new FileReader("f1.txt");
            FileWriter f2=new FileWriter("f2.txt");
            BufferedReader br=new BufferedReader(f1);
            String W1="Hello";
            String W2="Hyy";
            String line;
            int c=0;
            while((line=br.readLine())!=null)
            {
                String[] word=line.split("\\s");
                for(int i=0;i<word.length;i++)
                {
                    if(word[i].equals(W2))
                    {
                        c++;
                    }
                }
                line=line.replace(W1,W2);
            }
            System.out.println("C:"+c);
        }
        catch(Exception e)
        {
            System.out.print(e);
        }
    }
}