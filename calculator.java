package week1;
import java.util.Scanner;


/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[]args)
    {
        int a;
        int b;
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number");
        a=sc.nextInt();
        
        System.out.println("Enter second number");
        b=sc.nextInt();
        
         
        int sum=a+b;
        System.out.println("the sum is"+sum);
        int multiplication=a*b;
        System.out.println("the multiplication is"+multiplication);
        int div=a/b;
        System.out.println("the div is"+div);
        
    }
}