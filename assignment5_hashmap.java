import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class assignment5_hashmap{
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();
        System.out.println("Enter roll numbers and names of 5 students:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Roll Number: ");
            int roll = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.print("Name: ");
            String name = scanner.nextLine();
            students.put(roll, name);
        }
        System.out.println("\nRoll Number : Name");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        scanner.close();
    }
}
