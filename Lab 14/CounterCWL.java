import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CounterCWL
{
    public static void main(String[] args) throws FileNotFoundException
    {
        FileReader fout= new FileReader("d.txt");
        BufferedReader br=new BufferedReader(fout);
        int cc=0,cw=0,cl=0;
        String line;
        try {
            while((line = br.readLine())!= null)
            {
                cl++;
                cw+=line.split("\\s").length;
                cc+=line.length();   
            }
            System.out.println("lines= "+cl);
            System.out.println("words= "+cw);
            System.out.println("characters= "+cc);
            fout.close();
        } 
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}