import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

public class test {
    public static void main(String[] args) {
        System.out.println();
        String s1 = "abc", s2 = "edbaclm";
        int k = 5;
        System.out.println(containsVariation(s1, s2));

    }

    public static boolean containsVariation(String s1, String s2) {
        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();
        int k = s1.length();

        int start = 0, end = 0;
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> str1map = new HashMap<>();

        for (char c : str1) {
            str1map.merge(c, 1, Integer::sum);
        }

        while (end < str2.length) {
            map.merge(str2[end], 1, Integer::sum);

            if (end - start + 1 == k) {
                if (map.equals(str1map))
                    return true;
                map.merge(str2[start], -1, Integer::sum);
                if (map.get(str2[start]) == 0) {
                    map.remove(str2[start]);
                    start++;
                }

            }
            end++;
        }
        return false;

    }
}
