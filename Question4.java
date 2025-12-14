import java.util.*;

/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question4
{
    public static void main (String[] args)
    {
        Scanner s=new Scanner (System.in);
        System.out.println("\nEnter the array length");
        int length=s.nextInt();
        int[] array=new int[length]; 
        System.out.println("\nEnter the array ");
        for(int i=0; i<array.length; i++)
        {
            array[i]= s.nextInt();
        }
        System.out.println("The array are: ");
        for(int i=0; i<array.length; i++)
        {
            System.out.print(array[i]+"\t");
        }
        int sum=0,highest=0,lowest=array[0];
        double average=0;
         for(int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        System.out.println("\nSum of marks = " + sum);
        average = (double) sum /array.length;
        System.out.println("Average of marks = " + average);
        for(int i=0; i<array.length; i++)
        {
            if (array[i]> highest)
            {
                highest=array[i];
            }
            if (array[i]< lowest)
            {
                lowest=array[i];
            }
        }
        System.out.println("Highest " + highest);
        System.out.println("lowest " + lowest);
        
        
    }
}