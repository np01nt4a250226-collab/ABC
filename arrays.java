
/**
 * Write a description of class arrays here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class arrays
{
   public static void main(String[]args)
   {
       //i want to store age of 5 students
      int[] age={18,20,19,13,25};
      System.out.println("Length="+age.length);
      
      System.out.print(age[0]);
      System.out.print(age[1]);
      System.out.print(age[2]);
      System.out.print(age[3]);
      System.out.print(age[4]);
      //for loop
      for(int i=0; i<age.length;i++)
      {
          System.out.println(age[i]);
      }
      String[] module={"Cybersecurity fundamentals","Introductin to informaion system","Networking","Programming"};
      for(int i=0; i<=3;i++)
      {
          System.out.println(module[i]);
          
      }

      
      String[] name={"Aaska Shrestha","Aruna Sunar","Samriddhi Neupane","Sukriti Shrestha","Barsha Guragain"};
      for(int i=0; i<=4;i++)
      {
          System.out.println(name[i]);
      }
      
      
      
      
      
   }
}