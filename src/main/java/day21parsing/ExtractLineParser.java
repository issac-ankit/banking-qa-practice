package day21parsing;

public class ExtractLineParser {

    public static double getBalance(String line) {
        double balance;
        // Guard 1: if line is null, return -1
        if (line == null) {
            return -1;
        }
        // Setup:   cut the line at | into parts
        String[] parts = line.split("\\|");
        // Guard 2: if parts count is not 3, return -1
        if (parts.length != 3) {
            return -1;
        }
        // Return:  turn the middle part into a double and return it

        return Double.parseDouble(parts[1]);
    }

    public static void main(String[] args) {
        System.out.println(getBalance("ACC101|5000.50|SAVINGS"));    // 5000.5
        System.out.println(getBalance("ACC102|750|CURRENT"));        // 750.0
        System.out.println(getBalance("ACC103|900"));                // -1.0 (2 pieces)
        System.out.println(getBalance(null));                        // -1.0 (null)    <-- ADD THIS
        System.out.println(getBalance(""));                          // -1.0 (empty)
        System.out.println(getBalance("ACC104|500|SAVINGS|EXTRA"));  // -1.0 (4 pieces)
    }
}
