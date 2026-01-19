package palindrom;

public class Main {
    public static void main(String[] args) {
        System.out.println(isPalindrome(-121));
    }

    public static boolean isPalindrome(int x) {

        String str = String.valueOf(x);
        StringBuilder rev = new StringBuilder();
        for (int i = str.length()-1; i >= 0; i--) {
            rev.append(str.charAt(i));
        }

        return str.contentEquals(rev);
    }
}
