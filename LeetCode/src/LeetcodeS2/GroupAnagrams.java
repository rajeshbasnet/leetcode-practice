package LeetcodeS2;

import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> groupAnagram(String[] strs) {
        Map<String, List<String>> group = new HashMap<>();
        for (String str : strs) {
            char[] array = new char[26];
            for (int i = 0; i < str.length(); i++) {
                array[str.charAt(i) - 'a']++;
            }
            String key = new String(array);
            group.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(group.values().parallelStream().toList());
    }

    public static void main(String[] args) {
        groupAnagram(new String[]{"eat","tea","tan","ate","nat","bat"})
                .forEach(System.out::println);
    }
}
