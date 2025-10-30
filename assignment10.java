import java.util.Scanner;

public class assignment10 {

    // Function to calculate Euler's Totient function
    public static int eulerTotient(int n) {
        int result = n; // Initialize result as n

        // Check for every number from 2 to sqrt(n)
        for (int p = 2; p * p <= n; p++) {
            // Check if p is a factor of n
            if (n % p == 0) {
                // If yes, then update n and result
                while (n % p == 0)
                    n /= p;

                result -= result / p;
            }
        }

        // If n has a prime factor greater than sqrt(n)
        if (n > 1)
            result -= result / n;

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int N = sc.nextInt();

        int coprimeCount = eulerTotient(N);
        System.out.println("Count of numbers coprime with " + N + " is: " + coprimeCount);

        sc.close();
    }
}
