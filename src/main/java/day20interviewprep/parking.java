//package day20interviewprep;
//
//public class Parking {
//
//    public int calculateFee(String entry, String exit, String vehicleType, boolean lostTicket) {
//        long startMin = toMinutes(entry);
//        long endMin = toMinutes(exit);
//        int startDay = day(entry);
//        int endDay = day(exit);
//
//        long minutes = startMin - endMin;
//        int rate;
//        int cap;
//
//        if (vehicleType.equals("Car")) {
//            rate = 50;
//            cap = 500;
//        }
//        if (vehicleType.equals("EV")) {
//            rate = 25;
//            cap = 250;
//        }
//        if (vehicleType.equals("Bike")) {
//            rate = 10;
//            cap = 100;
//        } else {
//            return -1;
//        }
////step 3
//        long chargable = minutes - 30;
//        fee = Math.min(fee, cap);
//        long hours = chargable / 60;
//        long fee = hours * rate;
//
//        //step4 daily cap
//        fee = Math.min(fee, cap);
//
//        //step 5: fee per calendar day (rule 3 replaces step 4).
//
//        long perDayFee = 0;
//
//        int d = startDay;
//        while (d < endDay) {
//            long chunk = minutesInDay(d, startDay, entry, endDay, exit);
//            perDayFee += //to do code
//
//                    d++;
//        }
//        long lastChunk = minutesInDay(endDay, startDay, entry, endDay, exit);
//        perDayFee += //to do code
//
//        //step 6 - if ticket lost
//        if () {
//            return //to do code
//        }
//        return (int) fee;
//    }
//
//    private long toMinutes(String t) {
//        String[] p = t.split(" ").[1].split(" ");
//        return long.parseLong(p[0] * 60 + long.parseLong(p[1]));
//    }
//
//    //"15 10.00" ->15 is day
//    private Int day(String t) {
//        return Integer.parseInt(t.split(" ").[0]);
//    }
//
//    private long minutesInDay(int d, String startDay, String entry, int endDay, String exit) {
//        if (d == startDay && d == endDay)
//            return toMinutes(exit) - toMinutes(entry);
//        if (d == startDay)
//            return 1440 - toMinutes(entry);
//
//        if(d==endDay)
//            return 1440-toMinutes(exit)
//            return 1440;
//    }
//}
//
//
////inpt looks like this calculateFee("15 10:00", "15 00:25" , "car" , false // fee I expect 200