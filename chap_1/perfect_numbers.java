import java.util.*;

class perfect_numbers {

    // Static method
    public static List<Integer> calcPerfectNumbers(int max) {

        List<Integer> result = new ArrayList<>();

        // Check every number
        for (int num = 1; num <= max; num++) {

            int sum = 0;

            // Find proper divisors
            for (int i = 1; i <= num / 2; i++) {

                if (num % i == 0) {
                    sum += i;
                }
            }

            // Perfect number check
            if (sum == num) {
                result.add(num);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        System.out.println();
        System.out.println(calcPerfectNumbers(1000));
        System.out.println(calcPerfectNumbers(10000));
    }
}