package day22arrays;

public class NegativeCounter {

    public static int countNegative(double[] balances) {
        // Guard:  if balances is null, return 0
        if (balances == null || balances.length == 0) {
            return 0;
        }
        // Setup:  counter starts at 0
        int counter = 0;
// Loop:   for each balance, if it is below 0, add 1 to counter
        for (double balance : balances) {
            if (balance < 0) {
                counter = counter + 1;
            }
        }
        // Return: counter, after the loop
        return counter;
    }

    public static void main(String[] args) {
        System.out.println(countNegative(new double[]{5000.0, -200.0, -50.0, 100.0}));
        System.out.println(countNegative(new double[]{0.0, 300.0}));
        System.out.println(countNegative(new double[]{-1.0}));
        System.out.println(countNegative(new double[]{}));
        System.out.println(countNegative(null));


    }
}
