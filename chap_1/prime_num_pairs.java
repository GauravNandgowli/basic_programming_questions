
class prime_num_pairs {

    // Sieve
    public static boolean[] sieve(int n) {

        boolean[] isComposite = new boolean[n + 7];

        for (int i = 2; i * i <= n + 6; i++) {

            if (!isComposite[i]) {

                for (int j = i * i; j <= n + 6; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        return isComposite;
    }

    public static void primePairs(int n) {

        boolean[] isComposite = sieve(n);

        System.out.println("Twin Primes:");

        for (int i = 2; i + 2 <= n + 6; i++) {

            if (!isComposite[i] && !isComposite[i + 2]) {
                System.out.println(i + " = " + (i + 2));
            }
        }

        System.out.println("\nCousin Primes:");

        for (int i = 2; i + 4 <= n + 6; i++) {

            if (!isComposite[i] && !isComposite[i + 4]) {
                System.out.println(i + " = " + (i + 4));
            }
        }

        System.out.println("\nSexy Primes:");

        for (int i = 2; i + 6 <= n + 6; i++) {

            if (!isComposite[i] && !isComposite[i + 6]) {
                System.out.println(i + " = " + (i + 6));
            }
        }
    }

    public static void main(String[] args) {

        primePairs(50);
    }
}