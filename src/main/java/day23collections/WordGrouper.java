package day23collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordGrouper {

    public static Map<Integer, List<String>> groupByLength(List<String> words) {

        //guard- if words is null return empty list. note method returns map, so guard should be map
        if (words == null) {
            return new HashMap<>();
        }

        //set up an empty map
        Map<Integer, List<String>> groups = new HashMap<>();

        //conditions - for each in the word, iterate the words and then store length of the word.
        //if the word of the length is not exist then add. if exist put to the list
        for (String word : words) {
            int len = word.length();
            if (!groups.containsKey(len)) {
                groups.put(len, new ArrayList<>());
            }
            groups.get(len).add(word);
        }
        return groups;
    }

    public static void main(String[] args) {
        System.out.println(groupByLength(List.of("apple", "bat", "banana", "cat", "dog", "orange")));
        System.out.println(groupByLength(List.of("UPI", "NEFT", "IMPS")));
        System.out.println(groupByLength(new ArrayList<>()));
        System.out.println(groupByLength(null));
    }

}
