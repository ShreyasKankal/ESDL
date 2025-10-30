// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

public class assignment8 {

    private static int[] computeLPSArray(String pattern) {
        int length = pattern.length();
        int[] lps = new int[length];
        int j = 0;
        int i = 1;

        while (i < length) {
            if (pattern.charAt(i) == pattern.charAt(j)) {
                j++;
                lps[i] = j;
                i++;
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static List<Integer> KMPSearch(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        if (pattern.length() == 0 || text.length() == 0 || pattern.length() > text.length()) {
            return occurrences;
        }

        int[] lps = computeLPSArray(pattern);
        int i = 0;
        int j = 0;

        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                occurrences.add(i - j);
                j = lps[j - 1];
            } else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return occurrences;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        System.out.print("Enter the pattern: ");
        String pattern = scanner.nextLine();

        List<Integer> occurrences = KMPSearch(text, pattern);

        if (occurrences.isEmpty()) {
            System.out.println("No occurrences found.");
        } else {
            System.out.println("Pattern found at indices: " + occurrences);
        }

        scanner.close();
    }
}