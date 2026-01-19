package roman_to_integer;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println(romanToInt("III"));
    }

    public static int romanToInt(String s) {
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            char c2;
            if (i == s.length() - 1) {
                c2 = c;
            } else {
                c2 = s.charAt(i + 1);
            }

            if (map.containsKey(c)) {
                if (map.get(c) >= map.get(c2)) {
                    sum += map.get(c);
                } else {
                    sum -= map.get(c);
                }

            }
        }
        return sum;
    }
}
