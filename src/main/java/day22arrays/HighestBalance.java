package day22arrays;

public class HighestBalance {
    public static double highestBalance(double[] balances) {
        // Guard:  if balances is null or empty, return 0
        if (balances == null || balances.length == 0) return 0;

// Setup:  highest = first balance (balances[0])
        double highest = balances[0];
// Loop:   for each balance, if highest < balance, set highest = balance
        for (double balance : balances) {
            if (highest < balance) {
                highest = balance;
            }
        }
// Return: highest, after the loop
        return highest;
    }

    public static void main(String[] args) {
        System.out.println(highestBalance(new double[]{5000.0, 12000.0, 750.0}));
        System.out.println(highestBalance(new double[]{300.0}));
        System.out.println(highestBalance(new double[]{-500.0, -20.0, -900.0}));
        System.out.println(highestBalance(new double[]{2500.0, 2500.0}));
        System.out.println(highestBalance(new double[]{}));
        System.out.println(highestBalance(null));


    }
}
