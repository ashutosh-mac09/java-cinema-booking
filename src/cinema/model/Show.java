package cinema.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Show {
    private int showId;
    private int movieId;
    private LocalDate showDate;
    private LocalTime showTime;
    private String screenName;
    private String movieTitle;

    public Show() {
    }

    public Show(int showId, int movieId, LocalDate showDate, LocalTime showTime, String screenName, String movieTitle) {
        this.showId = showId;
        this.movieId = movieId;
        this.showDate = showDate;
        this.showTime = showTime;
        this.screenName = screenName;
        this.movieTitle = movieTitle;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    @Override
    public String toString() {
        return showDate + "  " + showTime + "  " + screenName;
    }
}
