public class decimal2roman {

    public static String toRomanNumber(int num) {

        int[] values = {
                1000, 900, 500, 400,
                100, 90, 50, 40,
                10, 9, 5, 4, 1
        };

        String[] romans = {
                "M", "CM", "D", "CD",
                "C", "XC", "L", "XL",
                "X", "IX", "V", "IV", "I"
        };

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {

            while (num >= values[i]) {

                result.append(romans[i]);
                num -= values[i];
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        System.out.println(toRomanNumber(17));
        System.out.println(toRomanNumber(444));
        System.out.println(toRomanNumber(1971));
        System.out.println(toRomanNumber(2020));
    }

}
