package day23collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NameGrouper {

    public static Map<Character, List<String>> groupByFirstLetter(List<String> names) {

        if (names == null) {
            return new HashMap<>();
        }

        Map<Character, List<String>> grpLetter = new HashMap<>();

        for (String name : names) {
            char first = name.charAt(0);
            if (!grpLetter.containsKey(first)) {
                grpLetter.put(first, new ArrayList<>());
            }

            grpLetter.get(first).add(name);
        }
        return grpLetter;
    }

    public static void main(String[] args) {
        System.out.println(groupByFirstLetter(List.of("Ravi", "Anu", "Raj", "Bala", "Arun")));
        System.out.println(groupByFirstLetter(new ArrayList<>()));
        System.out.println(groupByFirstLetter(null));
    }
}
