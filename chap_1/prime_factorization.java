import java.util.*;

public class prime_factorization {

    class Solution {

        public static List<Integer> calcPrimeFactors(int n) {

            List<Integer> factors = new ArrayList<>();

            // Handle factor 2 separately
            while (n % 2 == 0) {

                factors.add(2);

                n /= 2;
            }

            // Check only odd numbers
            for (int i = 3; i * i <= n; i += 2) {

                while (n % i == 0) {

                    factors.add(i);

                    n /= i;
                }
            }

            // Remaining prime factor
            if (n > 1) {
                factors.add(n);
            }

            return factors;
        }

        public static void main(String[] args) {

            System.out.println(calcPrimeFactors(8));
            System.out.println(calcPrimeFactors(14));
            System.out.println(calcPrimeFactors(42));
            System.out.println(calcPrimeFactors(1155));
            System.out.println(calcPrimeFactors(2222));
        }
    }
}