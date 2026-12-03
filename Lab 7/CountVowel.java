import java.util.Scanner;
class Sentence
{
    int vA,vE,vI,vO,vU;
    public void vowel()
    {
        Scanner victus=new Scanner(System.in);
        while(true)
        {
            System.out.print("Enter A Sentence:");
            String s1=victus.nextLine();
            if(s1.equals("quite"))
            {
                break;
            }
            for(int i=0;i<s1.length();i++)
            {
                char c=s1.charAt(i);
                if(c=='a'||c=='A'){vA++;}
                else if(c=='e'||c=='E'){vE++;}
                else if(c=='i'||c=='I'){vI++;}
                else if(c=='o'||c=='O'){vO++;}
                else if(c=='u'||c=='U'){vU++;}
            }
        }
        System.out.println("Number Of 'A' In Sentence:"+vA+"\nNumber Of 'E' In Sentence:"+vE+"\nNumber Of 'I' In Sentence:"+vI+"\nNumber Of 'O' In Sentence:"+vO+"\nNumber Of 'U' In Sentence:"+vU);
    }
}
public class CountVowel
{
    public static void main(String s[])
    {
        System.out.println("For Quit Enter 'qiut'");
        Sentence z=new Sentence();
        z.vowel();
    }   
}