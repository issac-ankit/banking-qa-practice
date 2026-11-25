package day20interviewprep;

public class MallParking {

    public int calculateFee(String entry, String exit, String vehicleType, boolean lostTicket) {

        // FIX 1: lost ticket check MOVED TO THE TOP.
        // At the end (step 6), a short stay would return 0 first and never reach it.
        if (lostTicket) {
            return 500;
        }

        long startMin = toMinutes(entry);
        long endMin = toMinutes(exit);
        int startDay = day(entry);
        int endDay = day(exit);

        // FIX 2: exit MINUS entry (was startMin - endMin), and add the full days in between
        long minutes = (long) (endDay - startDay) * 1440 + (endMin - startMin);

        // FIX 3: validate (was missing): exit cannot be before entry
        if (minutes < 0) {
            throw new IllegalArgumentException("Exit time is before entry time");
        }

        int rate;
        int cap;

        // FIX 4: else-if chain (was three separate ifs, so Car and EV fell into else -> -1)
        // FIX 5: equalsIgnoreCase, because input is "car" but code checked "Car"
        if (vehicleType.equalsIgnoreCase("Car")) {
            rate = 50;
            cap = 500;
        } else if (vehicleType.equalsIgnoreCase("EV")) {
            rate = 25;
            cap = 250;
        } else if (vehicleType.equalsIgnoreCase("Bike")) {
            rate = 10;
            cap = 100;
        } else {
            return -1;
        }

        // FIX 6: grace period (was "chargable = minutes - 30").
        // 30 minutes or less is free; otherwise EVERY started hour is charged (10:00 -> 13:25 = 200)
        if (minutes <= 30) {
            return 0;
        }

        // FIX 7: declare fee BEFORE using it (was "fee = Math.min(fee, cap)" before "long fee")
        // FIX 8: round UP to started hours: (minutes + 59) / 60 (was chargable / 60, which rounds down)
        long hours = (minutes + 59) / 60;
        long fee = hours * rate;

        //step4 daily cap
        fee = Math.min(fee, cap);

        //step 5: fee per calendar day (rule 3 replaces step 4).
        long perDayFee = 0;

        int d = startDay;
        while (d < endDay) {
            long chunk = minutesInDay(d, startDay, entry, endDay, exit);
            perDayFee += Math.min(((chunk + 59) / 60) * rate, cap);       // FIX 9: filled the "to do"
            d++;
        }
        long lastChunk = minutesInDay(endDay, startDay, entry, endDay, exit);
        perDayFee += Math.min(((lastChunk + 59) / 60) * rate, cap);       // FIX 10: filled the "to do"

        fee = perDayFee;                                                  // FIX 11: rule 3 replaces step 4

        //step 6 - if ticket lost -> moved to the top (FIX 1)

        return (int) fee;
    }

    // FIX 12: no dot before [1]  ->  split(" ")[1]
    // FIX 13: time is split by ":" (was " ")
    // FIX 14: Long (capital L), and convert to a number BEFORE multiplying (can't multiply a String)
    private long toMinutes(String t) {
        String[] p = t.split(" ")[1].split(":");
        return Long.parseLong(p[0]) * 60 + Long.parseLong(p[1]);
    }

    //"15 10:00" -> 15 is day
    // FIX 15: int (was Int), and no dot before [0]
    private int day(String t) {
        return Integer.parseInt(t.split(" ")[0]);
    }

    // FIX 16: startDay is int (was String), so d == startDay can compare
    private long minutesInDay(int d, int startDay, String entry, int endDay, String exit) {
        if (d == startDay && d == endDay)
            return toMinutes(exit) - toMinutes(entry);
        if (d == startDay)
            return 1440 - toMinutes(entry);
        if (d == endDay)
            return toMinutes(exit);          // FIX 17: midnight -> exit (was 1440 - toMinutes(exit))
        // FIX 18: missing ; added
        return 1440;
    }

    public static void main(String[] args) {
        MallParking p = new MallParking();           // methods aren't static, so create an object first

        System.out.println(p.calculateFee("15 10:00", "15 13:25", "car", false));   // Expected: 200
        System.out.println(p.calculateFee("15 10:00", "15 10:30", "car", false));   // Expected: 0
        System.out.println(p.calculateFee("15 10:00", "15 10:31", "car", false));   // Expected: 50
        System.out.println(p.calculateFee("15 10:00", "16 00:25", "car", false));   // Expected: 550
        System.out.println(p.calculateFee("15 22:00", "17 01:00", "Bike", false));  // Expected: 130
        System.out.println(p.calculateFee("15 10:00", "15 10:10", "EV", true));     // Expected: 500
    }
}