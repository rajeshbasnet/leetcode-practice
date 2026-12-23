package LeetcodeS2;

public class AnagramOfEachOther {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        var container = new int[26];

        for(int i = 0; i <= s.length() - 1; i++) {
            char charFromS = s.charAt(i);
            char charFromT = t.charAt(i);

            container[charFromS - 'a']++;
            container[charFromT - 'a']--;
        }

        for(int c: container) {
            if(c > 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("riot", "trie"));
    }
}
