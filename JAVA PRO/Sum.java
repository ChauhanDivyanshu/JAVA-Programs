public class Sum {
    public static void main(String args[]) {

        int n = 100, sum = 0, val = 1;
        // System.out.println("Enter the number: ", n);
        while (val <= n) {
            sum = sum + val;
            val = val + 1;
        }
        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }
}
