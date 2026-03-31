package cinema.model;

import java.sql.Timestamp;

public class BookingRecord {
    private int bookingId;
    private String movieTitle;
    private String screenName;
    private String showDate;
    private String showTime;
    private String seatLabel;
    private String zone;
    private double amount;
    private Timestamp bookingTime;

    public BookingRecord(int bookingId, String movieTitle, String screenName, String showDate, String showTime,
                         String seatLabel, String zone, double amount, Timestamp bookingTime) {
        this.bookingId = bookingId;
        this.movieTitle = movieTitle;
        this.screenName = screenName;
        this.showDate = showDate;
        this.showTime = showTime;
        this.seatLabel = seatLabel;
        this.zone = zone;
        this.amount = amount;
        this.bookingTime = bookingTime;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getScreenName() {
        return screenName;
    }

    public String getShowDate() {
        return showDate;
    }

    public String getShowTime() {
        return showTime;
    }

    public String getSeatLabel() {
        return seatLabel;
    }

    public String getZone() {
        return zone;
    }

    public double getAmount() {
        return amount;
    }

    public Timestamp getBookingTime() {
        return bookingTime;
    }
}
