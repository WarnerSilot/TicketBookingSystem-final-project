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
        System.out.println(getSeatNumber() + " | Regular | PHP "
                + getPrice() + " | " + getStatus());
    }
}
