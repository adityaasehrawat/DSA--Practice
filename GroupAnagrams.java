/*
 * Question: Given an array of strings, group the anagrams together.
 * Two strings are anagrams if they contain the same characters with
 * the same frequencies, in any order.
 *
 * Sample Input:
 * strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 *
 * Sample Output:
 * [[eat, tea, ate], [tan, nat], [bat]]
 * (Groups may appear in any order.)
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        // Sorted characters act as the key: anagrams share the same key.
        Map<String, List<String>> groups = new LinkedHashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs));
    }
}
