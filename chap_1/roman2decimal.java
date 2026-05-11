
public class roman2decimal {

    public static int value(char ch) {

        switch (ch) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
        }

        return 0;
    }

    public static int fromRomanNumber(String s) {

        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = value(s.charAt(i));

            // Check next symbol
            if (i + 1 < s.length()) {

                int next = value(s.charAt(i + 1));

                // Subtraction case
                if (current < next) {
                    sum -= current;
                } else {
                    sum += current;
                }

            } else {
                sum += current;
            }
        }

        return sum;
    }

    public static void main(String[] args) {

        System.out.println(fromRomanNumber("XVII"));
        System.out.println(fromRomanNumber("CDXLIV"));
        System.out.println(fromRomanNumber("MMXX"));
    }
}
