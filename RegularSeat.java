public class VipSeat extends Seat {

    public VipSeat(String seatNumber, double price) {
        super(seatNumber, "VIP", price);
    }

    @Override
    public double getPrice() {
        return getBasePrice() + 100;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-4s | %-7s | PHP %7.2f | %s%n",
                getSeatNumber(), "VIP", getPrice(), getStatus());
    }
}
