package day22arrays;

public class BalanceTotal {
    public static double totalBalance(double[] balances) {
        // Guard:  if balances is null, return 0
        if (balances == null) return 0;
// Setup:  sum starts at 0
        double sum = 0;
// Loop:   for each balance, add it to sum
        for (double b : balances) {
            sum = sum + b;
        }
// Return: sum, after the loop ends
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(totalBalance(new double[]{5000.0, 2500.0, 1000.0}));
        System.out.println(totalBalance(null));
        System.out.println(totalBalance(new double[]{}));
        System.out.println(totalBalance(new double[]{5000.0, -200.0}));


    }
}
