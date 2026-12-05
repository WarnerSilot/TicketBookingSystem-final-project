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
        System.out.println(getSeatNumber() + " | VIP | PHP "
                + getPrice() + " | " + getStatus());
    }
}
