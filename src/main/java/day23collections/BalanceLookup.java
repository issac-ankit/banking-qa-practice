package day23collections;

import java.util.HashMap;
import java.util.Map;

public class BalanceLookup {
    public static double getBalance(Map<String, Double> register, String accountNo) {
// Guard:  if register is null, return 0.0
        if (register == null) return 0.0;
// Return: register.getOrDefault(accountNo, 0.0)
        return register.getOrDefault(accountNo, 0.0);
    }

    public static void main(String[] args) {
        Map<String, Double> register = new HashMap<String, Double>();
        register.put("ACC1", 5000.0);
        register.put("ACC2", 300.0);
        register.put("ACC3", -150.0);

        System.out.println(getBalance(register, "ACC1"));   // case 1 → 5000.0
        System.out.println(getBalance(register, "ACC3"));   // case 2 → -150.0
        System.out.println(getBalance(register, "ACC9"));   // case 3 → null
        System.out.println(getBalance(register, "acc1"));   // case 4 → 0.0
        System.out.println(getBalance(null, "ACC1"));   // case 5 → 0.0


    }
}
