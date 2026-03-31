package cinema.dao;

import cinema.config.DBConnection;
import cinema.model.Show;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ShowDAO {
    public List<Show> getShowsByMovieId(int movieId) {
        List<Show> shows = new ArrayList<>();
        String sql = "SELECT s.show_id, s.movie_id, s.show_date, s.show_time, s.screen_name, m.title " +
                "FROM shows s JOIN movies m ON s.movie_id = m.movie_id " +
                "WHERE s.movie_id = ? ORDER BY s.show_date, s.show_time";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, movieId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    shows.add(new Show(
                            resultSet.getInt("show_id"),
                            resultSet.getInt("movie_id"),
                            resultSet.getDate("show_date").toLocalDate(),
                            resultSet.getTime("show_time").toLocalTime(),
                            resultSet.getString("screen_name"),
                            resultSet.getString("title")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return shows;
    }
}
