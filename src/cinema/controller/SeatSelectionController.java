package cinema.controller;

import cinema.dao.BookingDAO;
import cinema.dao.SeatDAO;
import cinema.model.Seat;
import cinema.model.Show;
import cinema.session.UserSession;
import cinema.view.SeatSelectionFrame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class SeatSelectionController {
    private final SeatSelectionFrame view;
    private final Show show;
    private final SeatDAO seatDAO;
    private final BookingDAO bookingDAO;
    private final Map<Integer, Seat> seatMap;
    private final Map<Integer, JToggleButton> buttonMap;
    private final Set<Integer> selectedSeatIds;

    public SeatSelectionController(SeatSelectionFrame view, Show show) {
        this.view = view;
        this.show = show;
        this.seatDAO = new SeatDAO();
        this.bookingDAO = new BookingDAO();
        this.seatMap = new LinkedHashMap<>();
        this.buttonMap = new LinkedHashMap<>();
        this.selectedSeatIds = new LinkedHashSet<>();
        initController();
        loadSeats();
    }

    private void initController() {
        view.getPayAndBookButton().addActionListener(e -> payAndBook());
        view.getRefreshButton().addActionListener(e -> loadSeats());
        view.getBackButton().addActionListener(e -> view.dispose());
    }

    private void loadSeats() {
        seatMap.clear();
        buttonMap.clear();
        selectedSeatIds.clear();
        view.getSeatGridPanel().removeAll();

        List<Seat> seats = seatDAO.getSeatsByShowId(show.getShowId());
        for (Seat seat : seats) {
            seatMap.put(seat.getSeatId(), seat);
            JToggleButton button = new JToggleButton(seat.getSeatLabel() + "\n$" + seat.getPrice());
            button.setFocusPainted(false);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.setOpaque(true);

            if (seat.isBooked()) {
                button.setBackground(new Color(255, 182, 193));
                button.setEnabled(false);
            } else {
                button.setBackground(new Color(144, 238, 144));
                button.addActionListener(e -> toggleSeat(seat.getSeatId()));
            }

            buttonMap.put(seat.getSeatId(), button);
            view.getSeatGridPanel().add(button);
        }

        updateSelectionLabels();
        view.getSeatGridPanel().revalidate();
        view.getSeatGridPanel().repaint();
    }

    private void toggleSeat(int seatId) {
        JToggleButton button = buttonMap.get(seatId);
        if (button == null || !button.isEnabled()) {
            return;
        }

        if (button.isSelected()) {
            selectedSeatIds.add(seatId);
            button.setBackground(new Color(255, 235, 59));
        } else {
            selectedSeatIds.remove(seatId);
            button.setBackground(new Color(144, 238, 144));
        }
        updateSelectionLabels();
    }

    private void updateSelectionLabels() {
        List<Seat> selectedSeats = getSelectedSeats();
        String labels = selectedSeats.isEmpty()
                ? "None"
                : selectedSeats.stream().map(Seat::getSeatLabel).collect(Collectors.joining(", "));
        double total = selectedSeats.stream().mapToDouble(Seat::getPrice).sum();

        view.getSelectedSeatsLabel().setText("Selected Seats: " + labels);
        view.getTotalPriceLabel().setText(String.format("Total Price: $%.2f", total));
    }

    private List<Seat> getSelectedSeats() {
        List<Seat> selectedSeats = new ArrayList<>();
        for (Integer seatId : selectedSeatIds) {
            Seat seat = seatMap.get(seatId);
            if (seat != null) {
                selectedSeats.add(seat);
            }
        }
        return selectedSeats;
    }

    private void payAndBook() {
        List<Seat> selectedSeats = getSelectedSeats();
        if (selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please select at least one seat.");
            return;
        }

        double total = selectedSeats.stream().mapToDouble(Seat::getPrice).sum();
        String seatLabels = selectedSeats.stream().map(Seat::getSeatLabel).collect(Collectors.joining(", "));

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Mock Payment\nMovie: " + show.getMovieTitle() +
                        "\nShow: " + show.getShowDate() + " " + show.getShowTime() +
                        "\nSeats: " + seatLabels +
                        String.format("\nTotal Amount: $%.2f\n\nConfirm payment and booking?", total),
                "Pay & Book",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean success = bookingDAO.bookSeats(UserSession.getCurrentUser().getUserId(), show.getShowId(), selectedSeats);
            if (success) {
                JOptionPane.showMessageDialog(view, "Booking successful.");
                loadSeats();
            } else {
                JOptionPane.showMessageDialog(view, "Booking failed. Some seats may already be booked. Refresh and try again.");
                loadSeats();
            }
        }
    }
}
