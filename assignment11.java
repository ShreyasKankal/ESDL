import java.util.Scanner;

public class assignment11 {

    public static int longestSubarrayWithSumAtMostK(int[] arr, int K) {
        int start = 0, end = 0;
        int currentSum = 0;
        int maxLength = 0;

        while (end < arr.length) {
            // Add current element to the window
            currentSum += arr[end];

            // Shrink window from the left if sum exceeds K
            while (currentSum > K && start <= end) {
                currentSum -= arr[start];
                start++;
            }

            // Update maximum length found so far
            maxLength = Math.max(maxLength, end - start + 1);

            // Expand window to include next element
            end++;
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array (N): ");
        int N = sc.nextInt();

        int[] arr = new int[N];
        System.out.println("Enter " + N + " integers:");
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int K = sc.nextInt();

        int result = longestSubarrayWithSumAtMostK(arr, K);
        System.out.println("Length of the longest subarray with sum ≤ " + K + " is: " + result);

        sc.close();
    }
}
