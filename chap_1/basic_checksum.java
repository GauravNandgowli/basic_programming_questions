public class basic_checksum {

    public static int calcChecksum(String s) {

        int sum = 0;

        // Traverse digits
        for (int i = 0; i < s.length(); i++) {

            // Convert char to digit
            int digit = s.charAt(i) - '0';

            // Position starts from 1
            // weights are postions
            System.out.println();
            System.out.println(digit);
            sum += digit * (i + 1);
        }

        return sum % 10;
    }

    public static void main(String[] args) {

        System.out.println(calcChecksum("11111"));
        System.out.println(calcChecksum("87654321"));
    }
}
