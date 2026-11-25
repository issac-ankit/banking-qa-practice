package day20interviewprep;

public class SecondLargestNumber {

    public static int secondLargest(int[] numbers) {
        // 1. Guard: need at least 2 numbers
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException("Need at least two numbers");
        }

        // 2. Start biggest and second at the smallest possible int
        int biggest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        // 3. For each number, update biggest and second
        for (int n : numbers) {
            if (n > biggest) {
                second = biggest;      // a. old biggest moves down
                biggest = n;           //    new number takes the top
            } else if (n > second && n != biggest) {
                second = n;            // b. new second-biggest
            }
        }

        // 4. If second never changed, all numbers were the same
        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No second largest: all numbers are equal");
        }

        // 5. Return the answer
        return second;
    }

    public static void main(String[] args) {
        System.out.println(secondLargest(new int[]{10, 40, 25, 30}));   // Expected: 30
        System.out.println(secondLargest(new int[]{5, 5, 3}));          // Expected: 3
        System.out.println(secondLargest(new int[]{-5, -2, -9}));       // Expected: -5
    }
}