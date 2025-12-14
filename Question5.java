import java.util.*;

/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main (String[] args)
    {
        Scanner s=new Scanner (System.in);
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        
         System.out.println("The Districts are:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the number of districts: ");
        int n = s.nextInt();
        s.nextLine();

        String[] updatedDistricts = new String[n];
        System.out.println("Enter the district names:");
        for (int i = 0; i < n; i++) {
            updatedDistricts[i] = s.nextLine();
        }

        System.out.println("\nUpdated Districts:");
        for (int i = 0; i < updatedDistricts.length; i++) {
            System.out.println((i + 1) + ". " + updatedDistricts[i]);
        }

    }
}