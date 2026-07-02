import java.util.Scanner;

public class Factorial {
    public static void main(String args[]) {
        int i, number, fact = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        number = sc.nextInt();

        for (i = number; i >= 1; i = i - 1) {
            fact = fact * i;
        }
        System.out.println("The factorial of the number " + number + " is " + fact);
    }
}
