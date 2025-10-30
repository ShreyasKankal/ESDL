import java.util.Scanner;

public class squarencube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int n = sc.nextInt();
        System.out.println("the sum of square of number is:" + (n * (n + 1) * ((2 * n) + 1)) / 6 + "\n");
        System.out.println("the sum of first n number is:" + (n * (n + 1)) / 2 + "\n");
    }
}
/*
 * import java.util.Scanner;
 * public class area {
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.println("enter the length of the rectangle:");
 * int l = sc.nextInt();
 * 
 * System.out.println("enter the width of the rectangle:");
 * int w = sc.nextInt();
 * 
 * System.out.println("the area of the rectangle is: "+ l*w +"\n");
 * }
 * }
 */