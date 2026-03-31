package cinema.dao;

import cinema.config.DBConnection;
import cinema.model.BookingRecord;
import cinema.model.Seat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
    public boolean bookSeats(int userId, int showId, List<Seat> selectedSeats) {
        String checkSql = "SELECT booking_id FROM bookings WHERE seat_id = ?";
        String insertSql = "INSERT INTO bookings(user_id, show_id, seat_id, amount) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement checkStatement = connection.prepareStatement(checkSql);
                 PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

                for (Seat seat : selectedSeats) {
                    checkStatement.setInt(1, seat.getSeatId());
                    try (ResultSet resultSet = checkStatement.executeQuery()) {
                        if (resultSet.next()) {
                            connection.rollback();
                            return false;
                        }
                    }
                }

                for (Seat seat : selectedSeats) {
                    insertStatement.setInt(1, userId);
                    insertStatement.setInt(2, showId);
                    insertStatement.setInt(3, seat.getSeatId());
                    insertStatement.setDouble(4, seat.getPrice());
                    insertStatement.addBatch();
                }

                insertStatement.executeBatch();
                connection.commit();
                return true;
            } catch (SQLException e) {
                connection.rollback();
                e.printStackTrace();
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<BookingRecord> getBookingsByUserId(int userId) {
        List<BookingRecord> bookings = new ArrayList<>();
        String sql = "SELECT b.booking_id, m.title, sh.screen_name, sh.show_date, sh.show_time, s.seat_label, s.zone, b.amount, b.booking_time " +
                "FROM bookings b " +
                "JOIN shows sh ON b.show_id = sh.show_id " +
                "JOIN movies m ON sh.movie_id = m.movie_id " +
                "JOIN seats s ON b.seat_id = s.seat_id " +
                "WHERE b.user_id = ? " +
                "ORDER BY sh.show_date DESC, sh.show_time DESC, s.seat_label";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, userId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    bookings.add(new BookingRecord(
                            resultSet.getInt("booking_id"),
                            resultSet.getString("title"),
                            resultSet.getString("screen_name"),
                            resultSet.getString("show_date"),
                            resultSet.getString("show_time"),
                            resultSet.getString("seat_label"),
                            resultSet.getString("zone"),
                            resultSet.getDouble("amount"),
                            resultSet.getTimestamp("booking_time")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public boolean cancelBooking(int bookingId, int userId) {
        String sql = "DELETE FROM bookings WHERE booking_id = ? AND user_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, bookingId);
            preparedStatement.setInt(2, userId);
            return preparedStatement.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
