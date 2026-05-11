import java.util.*;

/*
An Armstrong number is a number whose value is equal to the sum of the cubes of its digits.
Write a program to compute and return all three-digit Armstrong numbers.
*/

public class armstrong_numbers {

    public static List<Integer> calcArmstrongNumbers() {

        List<Integer> result = new ArrayList<>();

        // Check all 3-digit numbers
        for (int num = 100; num <= 999; num++) {

            int x = num / 100;

            int y = (num / 10) % 10;

            int z = num % 10;

            int sum = (x * x * x) +
                    (y * y * y) +
                    (z * z * z);

            if (sum == num) {
                result.add(num);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        System.out.println(calcArmstrongNumbers());
    }
}
