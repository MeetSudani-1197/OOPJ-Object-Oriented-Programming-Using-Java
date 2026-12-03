import java.io.File;

public class SearchFile
{
    public static void main(String arg[])
    {
        File f = new File("Student.txt");
        if(!f.exists())
        {
            System.out.println("File Note Found:");
        }
        else if(f.isFile())
        {
            System.out.println("File Size:"+f.length()+"bytes");
        }
        else if(f.isDirectory())
        {
            String [] fileLists = f.list();
             for(String file : fileLists)
             {
            System.out.println(file);
             }
        }
    }   
}