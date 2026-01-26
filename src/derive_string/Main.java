package derive_string;

public class Main {
        /*

Check if a given string can be derived from another string by circularly rotating it.
The rotation can be in a clockwise or anti-clockwise rotation.

Input: X = "ABCD", Y = "DABC"
Output: true
Explanation: "DABC" can be derived from "ABCD" by right-rotating it by 1 unit

*/


    //O(n)
    public static void main(String[] args) {
        String X = "ABCD";
        String Y = "DABC";

        System.out.println(check(X, Y));
    }

    public static boolean check(String X, String Y) {
        if (X == null || Y == null || X.isEmpty() || Y.isEmpty()) {
            return false;
        }

        String word = X + X;

        for (int i = 0; i < X.length(); i++) {

            String z = word.substring(i, i + X.length());

            if (z.equals(Y)) {
                return true;
            }
        }
        return false;
    }
}
