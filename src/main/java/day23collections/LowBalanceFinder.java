package day23collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LowBalanceFinder {
    public static List<String> lowBalanceAccounts(Map<String, Double> accounts) {
        //Guard
        if (accounts == null) {
            return new ArrayList<>();
        }

        List<String> result = new ArrayList<>();

        for (String account : accounts.keySet()) {
            double balance = accounts.get(account);
            if (balance < 1000) {
                result.add(account);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Map<String, Double> accounts = new HashMap<>();
        accounts.put("ACC1", 500.0);
        accounts.put("ACC2", 2500.0);
        accounts.put("ACC3", 999.0);
        System.out.println(lowBalanceAccounts(accounts));   // [ACC1, ACC3] (order may vary)
        System.out.println(lowBalanceAccounts(new HashMap<>())); // []
        System.out.println(lowBalanceAccounts(null));            // []
    }
}
