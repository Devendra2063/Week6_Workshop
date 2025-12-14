import java.util.*;

/**
 * Write a description of class tutorial here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tutorial
{
    public tutorial()
    {
        Scanner s=new Scanner (System.in);
        /*System.out.println("Enter a number");
        int num=s.nextInt();
        
        int[] age; // declaring an array
        age=new int[5]; // Constructing an array
        //int[] age=new int[5];
        
        int[] age=new int[5];
        System.out.println(age.length);
        
        age[0]=10;
        age[2]=20;
        age[3]=30;
        age[4]=40;
        age[5]=50;
        
        int firstElement=age[0];
        
        System.out.println(firstElement);
        
        int[] agr={5,10,15,20,25};
        
        int start=0;
        
        int end = agr.length-1;
        
        for(int i=start; i<=end; i++)
        {
            System.out.println(agr[i]);
        }
        
        
        
        System.out.println("Enter a number");
        int num=s.nextInt();
        int[] age=new int[num]; 
        
        for(int i=0; i<=num-1; i++)
        {
            System.out.println("Enter the element" +(i+1));
            age[i]=s.nextInt(); 
        }
        System.out.println("the element are :");
        
        for(int i=0; i<num; i++)
        {
            System.out.print("\t"+age[i]);
        }
        System.out.println("\nthe element in reverse are: ");
        
        for(int i=0; i<num; i++)
        {
            System.out.print("\t"+age[num-1-i]);
        }
        */
        int[][] matrix={ {1,2,3},{4,5,6},{7,8,9}};
        System.out.println("\n"+matrix[1][0]);
        System.out.println(matrix[1][1]);
        System.out.println(matrix[1][2]+"\n\n");
        
        for(int i=0; i<=matrix.length-1; i++)
        {
            for(int j=0; j<=matrix.length-1; j++)
            {
                System.out.print(matrix[i][j]+"\t");
            }System.out.println();
        }
    }
}