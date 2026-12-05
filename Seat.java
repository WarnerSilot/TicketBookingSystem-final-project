public abstract class Seat implements Bookable {
    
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
    public String getSeatNumber() {
        return seatNumber;
    }

    public String getType() {
        return type;
    }

    public double getBasePrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public abstract double getPrice();

    public abstract void displayInfo();
    
    @Override
    public void book() {
        if (status.equals("Open")) {
            status = "Booked";
        }
    }

    @Override
    public void cancel() {
        status = "Open";
    }
}
