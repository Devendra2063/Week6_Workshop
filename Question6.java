
/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
    public static void main (String[] args)
    {
        int[][] marks = {{80, 75}, {90, 85}};
        System.out.println("Marks Table:");
        System.out.println("Nepali\t English");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }
        for (int i = 0; i < 2; i++) {
            int total = 0;
            for (int j = 0; j <2; j++) {
                total += marks[i][j];
            }
        }
            System.out.println("Total marks of Student 1 is "+ (marks[0][0]+marks[0][1] ));
            System.out.println("Total marks of Student 2 is "+ (marks[1][0]+marks[1][1] ));
    }
}