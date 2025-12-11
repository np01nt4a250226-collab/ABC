
/**
 * Write a description of class sumofsquare here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class sumofsquare
{
    public static void main(String[]args)
    {
        int i=1;
        int sum=0;
        
        do
        {
            int j = i*i;
            
            sum += j;
            
            i++;
        }while(i<=10);
        
        System.out.print(sum);
    }
}