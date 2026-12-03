import java.util.Scanner;
class CommandScanner{
    public static void main(String args[]){
        Scanner gen=new Scanner(System.in);
        System.out.print("Enter int i & j:");
        int i=gen.nextInt();
        int j=gen.nextInt();
        System.out.println("i+j="+(i+j));
    }
}