package cinema.controller;

import cinema.dao.MovieDAO;
import cinema.dao.ShowDAO;
import cinema.model.Movie;
import cinema.model.Show;
import cinema.session.UserSession;
import cinema.view.LoginFrame;
import cinema.view.MovieSelectionFrame;
import cinema.view.MyBookingsFrame;
import cinema.view.SeatSelectionFrame;

import javax.swing.*;
import java.util.List;

public class MovieSelectionController {
    private final MovieSelectionFrame view;
    private final MovieDAO movieDAO;
    private final ShowDAO showDAO;

    public MovieSelectionController(MovieSelectionFrame view) {
        this.view = view;
        this.movieDAO = new MovieDAO();
        this.showDAO = new ShowDAO();
        initController();
        loadMovies();
    }

    private void initController() {
        view.getMovieComboBox().addActionListener(e -> loadShowsForSelectedMovie());
        view.getProceedButton().addActionListener(e -> openSeatSelection());
        view.getMyBookingsButton().addActionListener(e -> openMyBookings());
        view.getLogoutButton().addActionListener(e -> logout());
    }

    private void loadMovies() {
        List<Movie> movies = movieDAO.getAllMovies();
        JComboBox<Movie> movieComboBox = view.getMovieComboBox();
        movieComboBox.removeAllItems();
        for (Movie movie : movies) {
            movieComboBox.addItem(movie);
        }
        if (movieComboBox.getItemCount() > 0) {
            movieComboBox.setSelectedIndex(0);
            loadShowsForSelectedMovie();
        }
    }

    private void loadShowsForSelectedMovie() {
        Movie movie = (Movie) view.getMovieComboBox().getSelectedItem();
        JComboBox<Show> showComboBox = view.getShowComboBox();
        showComboBox.removeAllItems();
        if (movie == null) {
            return;
        }

        List<Show> shows = showDAO.getShowsByMovieId(movie.getMovieId());
        for (Show show : shows) {
            showComboBox.addItem(show);
        }
    }

    private void openSeatSelection() {
        Show show = (Show) view.getShowComboBox().getSelectedItem();
        if (show == null) {
            JOptionPane.showMessageDialog(view, "Please select a movie show first.");
            return;
        }

        String header = show.getMovieTitle() + " | " + show.getShowDate() + " | " + show.getShowTime() + " | " + show.getScreenName();
        SeatSelectionFrame seatSelectionFrame = new SeatSelectionFrame(header);
        new SeatSelectionController(seatSelectionFrame, show);
        seatSelectionFrame.setVisible(true);
    }

    private void openMyBookings() {
        MyBookingsFrame myBookingsFrame = new MyBookingsFrame();
        new MyBookingsController(myBookingsFrame);
        myBookingsFrame.setVisible(true);
    }

    private void logout() {
        UserSession.clear();
        LoginFrame loginFrame = new LoginFrame();
        new LoginController(loginFrame);
        loginFrame.setVisible(true);
        view.dispose();
    }
}
