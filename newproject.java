
/**
 * Write a description of class newproject here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

import java.util.Scanner;

public class newproject
{
    public static void main(String[] args)
    {
        
        Scanner obj=new Scanner(System.in);
        System.out.println("Please enter your marks");
        System.out.println(obj.nextDouble());
        double marks=obj.nextDouble();
        if(marks>50)
        {
            System.out.println("passed");
        }
        else
        {
            System.out.println("failed");
            
        }
    }
        
        
    
}
