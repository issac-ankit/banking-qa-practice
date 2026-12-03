package day23collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NameCounter {

    public static Map<String, Integer> countNames(List<String> names) {
        if (names == null) {
            return new HashMap<>();
        }
        Map<String, Integer> nameCount = new HashMap<>();


        for (String name : names) {
            nameCount.put(name, nameCount.getOrDefault(name, 0) + 1);
        }
        return nameCount;

    }

    public static void main(String[] args) {
        System.out.println(countNames(List.of("Ravi", "Anu", "Ravi")));
        System.out.println(countNames(List.of("Meena")));
        System.out.println(countNames(List.of("Anu", "Anu", "Anu")));
        System.out.println(countNames((new ArrayList<>())));
        System.out.println(countNames(null));


    }
}
