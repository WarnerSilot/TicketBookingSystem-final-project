public class RegularSeat extends Seat {

    public RegularSeat(String seatNumber, double price) {
        super(seatNumber, "Regular", price);
    }

    @Override
    public double getPrice() {
        return getBasePrice();
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-4s | %-7s | PHP %7.2f | %s%n",
                getSeatNumber(), "Regular", getPrice(), getStatus());
    }
}
