package cinema.controller;

import cinema.dao.BookingDAO;
import cinema.model.BookingRecord;
import cinema.session.UserSession;
import cinema.view.MyBookingsFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MyBookingsController {
    private final MyBookingsFrame view;
    private final BookingDAO bookingDAO;

    public MyBookingsController(MyBookingsFrame view) {
        this.view = view;
        this.bookingDAO = new BookingDAO();
        initController();
        loadBookings();
    }

    private void initController() {
        view.getRefreshButton().addActionListener(e -> loadBookings());
        view.getCancelTicketButton().addActionListener(e -> cancelSelectedTicket());
        view.getBackButton().addActionListener(e -> view.dispose());
    }

    private void loadBookings() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        List<BookingRecord> bookings = bookingDAO.getBookingsByUserId(UserSession.getCurrentUser().getUserId());
        for (BookingRecord booking : bookings) {
            model.addRow(new Object[]{
                    booking.getBookingId(),
                    booking.getMovieTitle(),
                    booking.getScreenName(),
                    booking.getShowDate(),
                    booking.getShowTime(),
                    booking.getSeatLabel(),
                    booking.getZone(),
                    booking.getAmount(),
                    booking.getBookingTime()
            });
        }
    }

    private void cancelSelectedTicket() {
        int row = view.getBookingsTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a booking row first.");
            return;
        }

        int bookingId = Integer.parseInt(view.getBookingsTable().getValueAt(row, 0).toString());
        String movie = view.getBookingsTable().getValueAt(row, 1).toString();
        String seat = view.getBookingsTable().getValueAt(row, 5).toString();

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Cancel ticket for " + movie + " seat " + seat + "?",
                "Cancel Ticket",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = bookingDAO.cancelBooking(bookingId, UserSession.getCurrentUser().getUserId());
            if (success) {
                JOptionPane.showMessageDialog(view, "Ticket cancelled successfully.");
                loadBookings();
            } else {
                JOptionPane.showMessageDialog(view, "Cancellation failed.");
            }
        }
    }
}
