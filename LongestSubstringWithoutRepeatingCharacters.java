/*
 * Question: Given a string, find the length of the longest substring
 * without repeating characters, and print that substring.
 *
 * Sample Input:
 * abcabcbb
 *
 * Sample Output:
 * Length: 3
 * Substring: abc
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.hasNextLine() ? scanner.nextLine() : "";
        scanner.close();

        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0;
        int bestStart = 0;
        int bestLength = 0;

        for (int end = 0; end < s.length(); end++) {
            char c = s.charAt(end);

            // Move the window past the previous occurrence of c.
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= start) {
                start = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, end);

            int length = end - start + 1;
            if (length > bestLength) {
                bestLength = length;
                bestStart = start;
            }
        }

        System.out.println("Length: " + bestLength);
        System.out.println("Substring: " + s.substring(bestStart, bestStart + bestLength));
    }
}
