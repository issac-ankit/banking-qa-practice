package day20interviewprep;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {

    public static String name = "banana";

    public static void countCharacters(String input) {
        if (input == null) {
            System.out.println("input is null");
            return;

        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char c = Character.toLowerCase(input.charAt(i));
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        for (Character key : counts.keySet()) {
            System.out.println(key + " =" + counts.get(key));

        }
    }

    public static void main(String[] args) {
        countCharacters("Banana");   // Expected: b = 1, a = 3, n = 2 (order may differ)
        countCharacters("BANK");     // Expected: b = 1, a = 1, n = 1, k = 1
        countCharacters(null);
    }
}