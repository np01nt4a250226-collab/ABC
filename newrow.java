
/**
 * Write a description of class newrow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class newrow
{
    public static void main(String[]args)
    {
        //row
        for (int i=1; i<=3; i++)
        {
            //columns
            for(int j=1; j<=i; j++)
            {
               System.out.print("*"); 
            }
            System.out.println();
        }
    }
}