import java.util.Scanner;

public class assignment7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string:");
        String s = sc.next();
        String reversed = new StringBuilder(s).reverse().toString();
        if (s.equals(reversed)) {
            System.out.println("yes, the string is aplindromic string.");
        } else {
            System.out.println("string is not palindromic.");
        }
    }
}
