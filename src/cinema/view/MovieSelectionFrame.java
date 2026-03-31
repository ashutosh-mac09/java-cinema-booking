package cinema.view;

import cinema.model.Movie;
import cinema.model.Show;

import javax.swing.*;
import java.awt.*;

public class MovieSelectionFrame extends JFrame {
    private JLabel welcomeLabel;
    private JComboBox<Movie> movieComboBox;
    private JComboBox<Show> showComboBox;
    private JButton proceedButton;
    private JButton myBookingsButton;
    private JButton logoutButton;

    public MovieSelectionFrame(String username) {
        setTitle("Cinema Seat Booking - Movie & Show Selection");
        setSize(620, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        welcomeLabel = new JLabel("Welcome, " + username, SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 12, 12));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 10, 40));

        centerPanel.add(new JLabel("Select Movie:"));
        movieComboBox = new JComboBox<>();
        centerPanel.add(movieComboBox);

        centerPanel.add(new JLabel("Select Date/Time Show:"));
        showComboBox = new JComboBox<>();
        centerPanel.add(showComboBox);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        proceedButton = new JButton("Proceed to Seats");
        myBookingsButton = new JButton("My Bookings");
        logoutButton = new JButton("Logout");
        bottomPanel.add(proceedButton);
        bottomPanel.add(myBookingsButton);
        bottomPanel.add(logoutButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JComboBox<Movie> getMovieComboBox() {
        return movieComboBox;
    }

    public JComboBox<Show> getShowComboBox() {
        return showComboBox;
    }

    public JButton getProceedButton() {
        return proceedButton;
    }

    public JButton getMyBookingsButton() {
        return myBookingsButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }
}
