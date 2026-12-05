import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String event = "School Concert";
        String date = "December 20, 2026";
        String time = "6:00 PM";

        Seat[] seats = {
            new RegularSeat("A1", 150),
            new RegularSeat("A2", 150),
            new RegularSeat("A3", 150),
            new RegularSeat("A4", 150),
            new RegularSeat("A5", 150),
            new VipSeat("B1", 200),
            new VipSeat("B2", 200),
            new VipSeat("B3", 200),
            new VipSeat("B4", 200),
            new VipSeat("B5", 200)
        };

        System.out.println("=== TICKET BOOKING SYSTEM ===");
        System.out.println("Event: " + event);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);

        viewSeats(seats);
    }

        public static void viewSeats(Seat[] seats) {

        System.out.println("\n=== SEAT LIST ===");

        for (Seat seat : seats) {
            seat.displayInfo();
        }
    }
}
