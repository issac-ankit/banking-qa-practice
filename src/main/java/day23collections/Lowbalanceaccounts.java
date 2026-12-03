package day23collections;

import java.util.ArrayList;
import java.util.List;

public class Lowbalanceaccounts {

    public static List<Double> lowBalances(List<Double> balances) {

        //Guard Clause
        if (balances == null) {
            return new ArrayList<>();
        }

        //Set up
        List<Double> result = new ArrayList<>();

        //condition
        for (double balance : balances) {
            if (balance < 1000) {
                result.add(balance);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(lowBalances(new ArrayList<>(List.of(500.0, 2500.0, 999.0, 1000.0))));
        System.out.println(lowBalances(new ArrayList<>(List.of(1500.0, 3000.0))));
        System.out.println(lowBalances(new ArrayList<>(List.of(-200.0))));
        System.out.println(lowBalances(new ArrayList<>()));
        System.out.println(lowBalances(null));

    }
}
