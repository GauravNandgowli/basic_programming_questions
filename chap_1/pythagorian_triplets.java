public class pythagorian_triplets {

    public static void findTriplets() {

        for (int a = 1; a < 100; a++) {

            for (int b = 1; b < 100; b++) {

                int cSquare = a * a + b * b;

                int c = (int) Math.sqrt(cSquare);

                // Verify perfect square
                if (c * c == cSquare && c < 100) {

                    System.out.println(
                            a + " " + b + " " + c);
                }
            }
        }
    }

    public static void main(String[] args) {

        findTriplets();
    }
}

// Computation of a 2 + b 2 = c 2 + d 2