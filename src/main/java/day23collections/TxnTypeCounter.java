package day23collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TxnTypeCounter {

    public static Map<String, Integer> countByType(List<String> types) {

        // Guard:  if types is null, return an empty map

        if (types == null) {
            return new HashMap<>();
        }
        // Setup:  counts = a new empty map

        Map<String, Integer> count = new HashMap<>();
        // Loop:   for each type: get its old count (or 0), add 1, put it back
        for (String type : types) {
            count.put(type, count.getOrDefault(type, 0) + 1);
        }
// Return: counts, after the loop
        return count;


    }

    public static void main(String[] args) {

        List<String> types = List.of("UPI", "NEFT", "UPI");
        System.out.println(countByType(types));
        System.out.println(countByType(List.of("IMPS")));
        System.out.println(countByType(List.of("UPI", "UPI", "UPI")));

        System.out.println(countByType(new ArrayList<>()));
        System.out.println(countByType(null));


    }
}
