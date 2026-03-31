package cinema.model;

public class Seat {
    private int seatId;
    private int showId;
    private String seatLabel;
    private String zone;
    private double price;
    private boolean booked;

    public Seat() {
    }

    public Seat(int seatId, int showId, String seatLabel, String zone, double price, boolean booked) {
        this.seatId = seatId;
        this.showId = showId;
        this.seatLabel = seatLabel;
        this.zone = zone;
        this.price = price;
        this.booked = booked;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public String getSeatLabel() {
        return seatLabel;
    }

    public void setSeatLabel(String seatLabel) {
        this.seatLabel = seatLabel;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}
