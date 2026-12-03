import java.util.Scanner;
class Complex
{   
    int real,imaginary;
    Complex()
    {
        real=0;
        imaginary=0;
    }
    Complex(int real,int imaginary)
    {
        this.real=real;
        this.imaginary=imaginary;
    }
    Complex add(Complex c1,Complex c2)
    {   
        this.real=c1.real+c2.real;
        this.imaginary=c1.imaginary+c2.imaginary;
        return this;
    }
    void getter(Complex c1)
    {
        System.out.println("Addition Complex Number:"+c1.real+"+i"+c1.imaginary);
    }
}
public class ConstructorOverloading 
{
    public static void main(String s[])
    {
        Scanner chatur=new Scanner(System.in);
        System.out.println("Enter Real Part And Complex Part Of First Comlex No.:");
        Complex c1=new Complex(chatur.nextInt(),chatur.nextInt());
        System.out.println("Enter Real Part And Complex Part Of Second Comlex No.:");
        Complex c2=new Complex(chatur.nextInt(),chatur.nextInt());
        Complex c3=new Complex();
        c3.add(c1, c2);
        c3.getter(c3);
    }
}