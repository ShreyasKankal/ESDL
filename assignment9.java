import java.util.*;

public class assignment9 {
    // Function to build suffix array
    public static int[] buildSuffixArray(String s) {
        int n = s.length();
        Integer[] sa = new Integer[n]; // suffix array as Integer array for sorting with comparator
        int[] rank = new int[n]; // rank array
        int[] temp = new int[n]; // temporary rank array

        // Initial ranking based on the first character
        for (int i = 0; i < n; i++) {
            sa[i] = i;
            rank[i] = s.charAt(i) - 'a';
        }

        for (int k = 1; k < n; k <<= 1) {
            final int K = k;

            // Sort suffixes based on first k characters using comparator with if-else
            Arrays.sort(sa, (a, b) -> {
                if (rank[a] != rank[b]) {
                    return Integer.compare(rank[a], rank[b]);
                }
                int rankA, rankB;
                if (a + K < n) {
                    rankA = rank[a + K];
                } else {
                    rankA = -1;
                }
                if (b + K < n) {
                    rankB = rank[b + K];
                } else {
                    rankB = -1;
                }
                return Integer.compare(rankA, rankB);
            });

            // Build temporary rank array based on sorted order
            temp[sa[0]] = 0;
            for (int i = 1; i < n; i++) {
                temp[sa[i]] = temp[sa[i - 1]];
                int prev = sa[i - 1], curr = sa[i];
                if (rank[curr] != rank[prev]) {
                    temp[curr]++;
                } else {
                    int prevNextRank, currNextRank;
                    if (prev + K < n)
                        prevNextRank = rank[prev + K];
                    else
                        prevNextRank = -1;

                    if (curr + K < n)
                        currNextRank = rank[curr + K];
                    else
                        currNextRank = -1;

                    if (currNextRank != prevNextRank) {
                        temp[curr]++;
                    }
                }
            }

            // Copy temporary ranks back to rank array
            System.arraycopy(temp, 0, rank, 0, n);

            // If all ranks are distinct, no need to continue
            if (rank[sa[n - 1]] == n - 1)
                break;
        }

        // Convert Integer[] to int[] before returning
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = sa[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        int[] suffixArray = buildSuffixArray(s);

        for (int i = 0; i < suffixArray.length; i++) {
            System.out.print(suffixArray[i]);
            if (i < suffixArray.length - 1)
                System.out.print(" ");
        }
        System.out.println();
        sc.close();
    }
}
