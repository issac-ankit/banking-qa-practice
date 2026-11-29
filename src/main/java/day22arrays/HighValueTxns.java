package day22arrays;

import java.util.ArrayList;
import java.util.List;

public class HighValueTxns {
    public static List<Double> highValueTxns(List<Double> txns) {
        // Guard:  if txns is null, return an empty list
        if (txns == null) {
            return new ArrayList<>();
        }
// Setup:  result = empty list
        List<Double> result = new ArrayList<>();
// Loop:   for each txn, if txn > 10000, add txn to result
        for (double txn : txns) {
            if (txn > 10000) {
                result.add(txn);
            }
        }
// Return: result, after the loop
        return result;

    }

    public static void main(String[] args) {
        List<Double> case1 = List.of(5000.0, 12000.0, 800.0, 15000.0);
        System.out.println(highValueTxns(case1));
        System.out.println(highValueTxns(new ArrayList<>()));   // empty list
        System.out.println(highValueTxns(null));
        System.out.println(highValueTxns(List.of(10000.0, 9999.0)));
        System.out.println(highValueTxns(List.of(25000.0)));
    }
}
