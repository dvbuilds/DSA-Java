public class Palindrome {
    public static boolean isPalindrome(String str) {
        int n = str.length();
        int i = 0;
        int j = n - 1;

        StringBuilder rev = new StringBuilder();

        while(i <= n && j >= 0) {
            rev.append(str.charAt(j));
            i++;
            j--;
        }

        if(str.equals(rev.toString())) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        String str = "apple";

        if(isPalindrome(str)) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }
}
