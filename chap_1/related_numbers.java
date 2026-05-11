import java.util.*;

public class related_numbers {

    // Sum of proper divisors
    public static int divisorSum(int n) {

        int sum = 1;

        // Optimization using sqrt
        for (int i = 2; i * i <= n; i++) {

            if (n % i == 0) {

                sum += i;

                // Avoid duplicate for perfect square
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }

        return n == 1 ? 0 : sum;
    }

    public static Map<Integer, Integer> calcFriends(int limit) {

        Map<Integer, Integer> friends = new LinkedHashMap<>();

        for (int n1 = 2; n1 <= limit; n1++) {

            int n2 = divisorSum(n1);

            // Avoid duplicates
            if (n2 > n1) {

                if (divisorSum(n2) == n1) {

                    friends.put(n1, n2);
                }
            }
        }

        return friends;
    }

    public static void main(String[] args) {

        System.out.println(calcFriends(10000));
    }
}
