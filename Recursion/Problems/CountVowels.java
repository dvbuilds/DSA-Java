public class CountVowels {
    public static int countVowels(String str) {
        int count = 0;

        char[] vowels = {'a', 'e', 'i', 'o', 'u'};

        str.toString();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z' ) {
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String str = "appointment";
        int countVowels = countVowels(str);

        System.out.println(countVowels);
    }
}
