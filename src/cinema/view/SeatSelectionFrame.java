package cinema.view;

import javax.swing.*;
import java.awt.*;

public class SeatSelectionFrame extends JFrame {
    private JLabel showInfoLabel;
    private JPanel seatGridPanel;
    private JLabel selectedSeatsLabel;
    private JLabel totalPriceLabel;
    private JButton payAndBookButton;
    private JButton refreshButton;
    private JButton backButton;

    public SeatSelectionFrame(String headerText) {
        setTitle("Cinema Seat Booking - Seat Selection");
        setSize(920, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        showInfoLabel = new JLabel(headerText, SwingConstants.CENTER);
        showInfoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(showInfoLabel);

        JLabel screenLabel = new JLabel("SCREEN", SwingConstants.CENTER);
        screenLabel.setOpaque(true);
        screenLabel.setBackground(new Color(230, 230, 230));
        screenLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(screenLabel);

        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        legendPanel.add(createLegend("Available", new Color(144, 238, 144)));
        legendPanel.add(createLegend("Booked", new Color(255, 182, 193)));
        legendPanel.add(createLegend("Selected", new Color(255, 235, 59)));
        topPanel.add(legendPanel);

        add(topPanel, BorderLayout.NORTH);

        seatGridPanel = new JPanel(new GridLayout(6, 8, 8, 8));
        seatGridPanel.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        add(seatGridPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 8, 8));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        selectedSeatsLabel = new JLabel("Selected Seats: None");
        totalPriceLabel = new JLabel("Total Price: $0.00");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        payAndBookButton = new JButton("Pay & Book");
        refreshButton = new JButton("Refresh Seats");
        backButton = new JButton("Back");
        buttonPanel.add(payAndBookButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        bottomPanel.add(selectedSeatsLabel);
        bottomPanel.add(totalPriceLabel);
        bottomPanel.add(buttonPanel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createLegend(String text, Color color) {
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        JLabel colorBox = new JLabel("   ");
        colorBox.setOpaque(true);
        colorBox.setBackground(color);
        colorBox.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        wrapper.add(colorBox);
        wrapper.add(new JLabel(text));
        return wrapper;
    }

    public JPanel getSeatGridPanel() {
        return seatGridPanel;
    }

    public JLabel getSelectedSeatsLabel() {
        return selectedSeatsLabel;
    }

    public JLabel getTotalPriceLabel() {
        return totalPriceLabel;
    }

    public JButton getPayAndBookButton() {
        return payAndBookButton;
    }

    public JButton getRefreshButton() {
        return refreshButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
