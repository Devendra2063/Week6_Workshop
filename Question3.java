import java.util.*;

/**
 * Write a description of class Question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question3
{
    public static void main(String[] args)
    {
        
        String[] student={"Saroj","Shushant","Ujjwal","Rabina","Sandesh"}; 
        System.out.println("\nEnter 5 student name :");
        for(int i=0; i<student.length; i++)
        {
            System.out.print(student[i]+"\t");
        }
        System.out.println("\nthe third student is:"+student[2]);
        student[4]="Devendra";
        System.out.println("the updated student is:"+student[4]);
        
        for(int i=0; i<student.length; i++)
        {
            System.out.print(student[i]+"\t");
        }
    }
}