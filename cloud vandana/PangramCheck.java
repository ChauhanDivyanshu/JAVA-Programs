import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class PangramCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine().toLowerCase(); // Convert to lowercase for case-insensitive comparison
        scanner.close();

        boolean isPangram = isPangram(input);
        if (isPangram) {
            System.out.println("The input is a pangram.");
        } else {
            System.out.println("The input is not a pangram.");
        }
    }

    public static boolean isPangram(String input) {
        // Define a set to store the unique characters
        Set<Character> characterSet = new HashSet<>();

        // Iterate through each character in the input
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                characterSet.add(c);
            }
        }

        // Check if all letters from 'a' to 'z' are present in the set
        for (char c = 'a'; c <= 'z'; c++) {
            if (!characterSet.contains(c)) {
                return false;
            }
        }

        return true;
    }
}