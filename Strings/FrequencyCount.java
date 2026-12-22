import  java.util.HashSet;

public class FrequencyCount {
    public static void countFrequency (String str) {
        int[] freq = new int[26];

        str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(ch >= 'a'&& ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        for (int i = 0; i < freq.length; i++) {
            if(freq[i] > 0){
                System.out.println((char)(i + 'a') + " has frequency " + freq[i]);
            }
        }


    }

    public static void main(String[] args) {
        countFrequency("programming");
    }
}
