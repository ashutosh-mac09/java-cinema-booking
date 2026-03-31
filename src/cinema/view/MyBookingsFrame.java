package cinema.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MyBookingsFrame extends JFrame {
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    private JButton cancelTicketButton;
    private JButton refreshButton;
    private JButton backButton;

    public MyBookingsFrame() {
        setTitle("Cinema Seat Booking - My Bookings");
        setSize(980, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("My Bookings", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{
                "Booking ID", "Movie", "Screen", "Date", "Time", "Seat", "Zone", "Amount", "Booked At"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        cancelTicketButton = new JButton("Cancel Ticket");
        refreshButton = new JButton("Refresh");
        backButton = new JButton("Back");
        bottomPanel.add(cancelTicketButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JTable getBookingsTable() {
        return bookingsTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getCancelTicketButton() {
        return cancelTicketButton;
    }

    public JButton getRefreshButton() {
        return refreshButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
