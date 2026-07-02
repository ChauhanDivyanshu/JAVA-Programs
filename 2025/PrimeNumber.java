
// Find the Prime Number from the given Array.
import java.util.ArrayList;
import java.util.List;

public class PrimeNumber {
    public static void main(String args[]) {
        int[] arr = { 2, 3, 4, 5, 10, 13, 17, 20 };
        List<Integer> primes = new ArrayList<>();

        for (int num : arr) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        System.out.println("Prime numbers: " + primes);

    }

    private static boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}
