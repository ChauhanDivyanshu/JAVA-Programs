import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RomanToInteger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Roman number: ");
        String romannumber = scanner.nextLine();
        scanner.close();

        int result = romanToInt(romannumber);
        System.out.println("Integer Number is : " + result);
    }

    public static int romanToInt(String s) {
        // Create a map to store the values of Roman numbers
        Map<Character, Integer> romanValues = new HashMap<>();
        romanValues.put('I', 1);
        romanValues.put('V', 5);
        romanValues.put('X', 10);
        romanValues.put('L', 50);
        romanValues.put('C', 100);
        romanValues.put('D', 500);
        romanValues.put('M', 1000);

        int result = 0;
        int prevValue = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            char currentChar = s.charAt(i);
            int currentValue = romanValues.get(currentChar);

            if (currentValue < prevValue) {
                result -= currentValue; // Subtract if the current value is smaller than the previous
            } else {
                result += currentValue; // Add if the current value is greater or equal to the previous
            }

            prevValue = currentValue;
        }

        return result;
    }
}