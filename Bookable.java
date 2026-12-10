    import java.util.Scanner;

    public class BookingApp {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            Event event = new Event("School Concert",
                            "December 20, 2026",
                            "6:00 PM");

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

            while (true) {

                System.out.println("\n=== TICKET BOOKING SYSTEM ===");
                System.out.println("[1] View Seats");
                System.out.println("[2] Book Seats");
                System.out.println("[0] Exit");

                int choice = readNumber(sc, "Enter choice: ");

                if (choice == 1) {

                    System.out.println("Event: " + event.getName());
                    System.out.println("Date: " + event.getDate());
                    System.out.println("Time: " + event.getTime());

                    viewSeats(seats);

                } else if (choice == 2) {

                    bookSeats(seats, sc, event);

                } else if (choice == 0) {

                    System.out.println("Thank you!");
                    break;

                } else {

                    System.out.println("Invalid choice.");
                }
            }

            sc.close();
        }

        public static void viewSeats(Seat[] seats) {

            System.out.println("\n=== SEAT LIST ===");

            for (Seat seat : seats) {
                seat.displayInfo();
            }
        }

        public static void bookSeats(Seat[] seats, Scanner sc,
                                Event event) {

            Seat[] bookedSeats = new Seat[seats.length];

            int count = 0;
            double total = 0;

            viewSeats(seats);

            while (true) {

                System.out.print("Enter seat number (0 to finish): ");
                String number = sc.nextLine().trim();

                if (number.equals("0")) {
                    break;
                }

                Seat selected = null;

                for (Seat seat : seats) {

                    if (seat.getSeatNumber().equalsIgnoreCase(number)) {
                        selected = seat;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Seat not found.");
                    continue;
                }

                if (selected.getStatus().equals("Booked")) {
                    System.out.println("Seat is already booked.");
                    continue;
                }

                Bookable booking = selected;
                booking.book();

                bookedSeats[count] = selected;
                count++;

                total = total + selected.getPrice();

                System.out.println("Seat booked successfully.");
            }

            if (count == 0) {
                System.out.println("No seats selected.");
                return;
            }

            System.out.println("\n=== TICKET SUMMARY ===");
            System.out.println("Event: " + event.getName());
            System.out.println("Date: " + event.getDate());
            System.out.println("Time: " + event.getTime());

            for (int i = 0; i < count; i++) {

                System.out.printf("Seat: %s | PHP %.2f%n",
                        bookedSeats[i].getSeatNumber(), bookedSeats[i].getPrice());
            }

            System.out.println("Total Seats: " + count);
            System.out.printf("Total: PHP %.2f%n", total);
            System.out.println("Booking successful!");
        }

        public static int readNumber(Scanner sc, String message) {

            System.out.print(message);

            if (!sc.hasNextInt()) {
                sc.nextLine();
                return -1;
            }

            int number = sc.nextInt();
            sc.nextLine();

            return number;
        }
    }
