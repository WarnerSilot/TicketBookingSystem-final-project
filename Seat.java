public abstract class Seat {

    private String seatNumber;
    private String type;
    private double price;
    private String status;

    public Seat(String seatNumber, String type, double price) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.price = price;
        this.status = "Open";
    }
}
