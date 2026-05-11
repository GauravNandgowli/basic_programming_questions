import java.util.*;

class seive_of_eratosthenes {

    public static List<Integer> calcPrimesUpTo(int n) {

        List<Integer> primes = new ArrayList<>();

        // Edge case
        if (n < 2) {
            return primes;
        }

        // false = prime
        boolean[] isComposite = new boolean[n + 1];

        // 2 is the only even prime
        primes.add(2);

        // Check only odd numbers
        for (int i = 3; i * i <= n; i += 2) {

            if (!isComposite[i]) {

                // Mark only odd multiples
                for (int j = i * i; j <= n; j += 2 * i) {
                    isComposite[j] = true;
                }
            }
        }

        // Collect odd primes
        for (int i = 3; i <= n; i += 2) {

            if (!isComposite[i]) {
                primes.add(i);
            }
        }

        return primes;
    }

    public static void main(String[] args) {

        System.out.println(calcPrimesUpTo(15));
        System.out.println(calcPrimesUpTo(25));
        System.out.println(calcPrimesUpTo(50));
    }
}