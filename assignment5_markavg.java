import java.util.Scanner;
import java.util.Vector;
public class assignment5_markavg{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Vector<Integer> marks = new Vector<>();
        int numberOfSubjects = 5;
        int total = 0;
        System.out.println("Enter marks for " + numberOfSubjects + " subjects:");
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            int mark = scanner.nextInt();
            marks.add(mark);
            total += mark;
        }
        double average = (double) total / numberOfSubjects;
        System.out.println("Average marks: " + average);
        scanner.close();
    }
}