package cinema.dao;

import cinema.config.DBConnection;
import cinema.model.Seat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {
    public List<Seat> getSeatsByShowId(int showId) {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT s.seat_id, s.show_id, s.seat_label, s.zone, s.price, " +
                "CASE WHEN b.booking_id IS NULL THEN 0 ELSE 1 END AS booked " +
                "FROM seats s LEFT JOIN bookings b ON s.seat_id = b.seat_id " +
                "WHERE s.show_id = ? ORDER BY s.seat_label";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, showId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    seats.add(new Seat(
                            resultSet.getInt("seat_id"),
                            resultSet.getInt("show_id"),
                            resultSet.getString("seat_label"),
                            resultSet.getString("zone"),
                            resultSet.getDouble("price"),
                            resultSet.getBoolean("booked")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return seats;
    }
}
