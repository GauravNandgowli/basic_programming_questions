import java.util.*;

public class max_change_calculator {

    class Solution {

        public static int calcMaxPossibleChange(int[] coins) {

            Arrays.sort(coins);

            int change = 0;

            for (int coin : coins) {

                // Gap found
                if (coin > change + 1) {
                    break;
                }

                change += coin;
            }

            return change;
        }

        public static void main(String[] args) {

            System.out.println(
                    calcMaxPossibleChange(new int[] { 1 }));

            System.out.println(
                    calcMaxPossibleChange(new int[] { 1, 1 }));

            System.out.println(
                    calcMaxPossibleChange(new int[] { 1, 5 }));

            System.out.println(
                    calcMaxPossibleChange(new int[] { 1, 2, 4 }));

            System.out.println(
                    calcMaxPossibleChange(new int[] { 1, 2, 3, 7 }));

            System.out.println(
                    calcMaxPossibleChange(
                            new int[] { 1, 1, 1, 1, 5, 10, 20, 50 }));
        }
    }
}
