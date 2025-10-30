import java.util.Scanner;

public class StringOperationsMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String s1 = "Hello, ";
        String s2 = "World";
        System.out.println(" String Operations Menu ");
        System.out.println("Available commands:");
        System.out.println("length, concat, charAt, substring, toUpperCase, toLowerCase, trim,");
        System.out.println("replace, equals, contains, startsWith, endsWith, indexOf, split, isEmpty");
        System.out.print("\nEnter the string operation you want to perform: ");

        String command = scanner.nextLine();

        switch (command) {
            case "length":
                System.out.println("Length of s1: " + s1.length());
                break;

            case "concat":
                System.out.println("Concatenation of s1 and s2: " + s1.concat(s2));
                break;

            case "charAt":
                System.out.print("Enter the index number: ");
                int index = scanner.nextInt();
                if (index >= 0 && index < s1.length()) {
                    System.out.println("Character at index " + index + " of s1: " + s1.charAt(index));
                } else {
                    System.out.println("Index out of bounds!");
                }
                break;

            case "substring":
                System.out.print("Enter start index: ");
                int start = scanner.nextInt();
                System.out.print("Enter end index: ");
                int end = scanner.nextInt();
                if (start >= 0 && end <= s1.length() && start < end) {
                    System.out.println("Substring: " + s1.substring(start, end));
                } else {
                    System.out.println("Invalid range!");
                }
                break;

            case "toUpperCase":
                System.out.println("s1 in uppercase: " + s1.toUpperCase());
                break;

            case "toLowerCase":
                System.out.println("s2 in lowercase: " + s2.toLowerCase());
                break;

            case "trim":
                String s3 = "  Hello World  ";
                System.out.println("Trimmed string: '" + s3.trim() + "'");
                break;

            case "replace":
                System.out.println("Replace 'l' with 'p' in s1: " + s1.replace('l', 'p'));
                break;

            case "equals":
                System.out.println("s1 equals \"Hello\": " + s1.equals("Hello"));
                break;

            case "contains":
                System.out.println("s1 contains \"ell\": " + s1.contains("ell"));
                break;

            case "startsWith":
                System.out.println("s1 starts with \"He\": " + s1.startsWith("He"));
                break;

            case "endsWith":
                System.out.println("s1 ends with \"lo\": " + s1.endsWith("lo"));
                break;

            case "indexOf":
                System.out.println("First index of 'l' in s1: " + s1.indexOf('l'));
                break;

            case "split":
                String s4 = "apple,banana,cherry";
                String[] fruits = s4.split(",");
                System.out.println("Split fruits:");
                for (String fruit : fruits) {
                    System.out.println(fruit);
                }
                break;

            case "isEmpty":
                String empty = "";
                System.out.println("Is empty string empty? " + empty.isEmpty());
                System.out.println("Is s1 empty? " + s1.isEmpty());
                break;

            default:
                System.out.println(" Unknown command. Please try again.");
        }

        scanner.close();
    }
}
