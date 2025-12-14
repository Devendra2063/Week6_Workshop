import java.util.*;

/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question7
{
     public static void main (String[] args)
    {
        Scanner s=new Scanner (System.in);
        String[][] seats=new String[2][3];
        for (int i = 0; i < 2; i++) {
            System.out.println("Enter the student in row "+(i+1));
            for (int j = 0; j < 3; j++) {
                System.out.println("\nEnter the student in column "+(i+1));
                seats[i][j]=s.nextLine();
            }
        }
        System.out.println("The student are :");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                if(seats[i][j].equals("0"))
                {
                    seats[i][j]="Empty";
                }
                System.out.print(seats[i][j]+"\t");
            }
            System.out.println();
        }
    }
}