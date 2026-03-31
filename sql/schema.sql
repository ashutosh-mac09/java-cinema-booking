CREATE DATABASE IF NOT EXISTS cinema_booking_system;
USE cinema_booking_system;

DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS seats;
DROP TABLE IF EXISTS shows;
DROP TABLE IF EXISTS movies;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movies (
    movie_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    genre VARCHAR(50),
    duration_minutes INT NOT NULL
);

CREATE TABLE shows (
    show_id INT PRIMARY KEY AUTO_INCREMENT,
    movie_id INT NOT NULL,
    show_date DATE NOT NULL,
    show_time TIME NOT NULL,
    screen_name VARCHAR(50) NOT NULL,
    FOREIGN KEY (movie_id) REFERENCES movies(movie_id) ON DELETE CASCADE
);

CREATE TABLE seats (
    seat_id INT PRIMARY KEY AUTO_INCREMENT,
    show_id INT NOT NULL,
    seat_label VARCHAR(10) NOT NULL,
    zone VARCHAR(20) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (show_id) REFERENCES shows(show_id) ON DELETE CASCADE,
    UNIQUE KEY uq_show_seat (show_id, seat_label)
);

CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    show_id INT NOT NULL,
    seat_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (show_id) REFERENCES shows(show_id) ON DELETE CASCADE,
    FOREIGN KEY (seat_id) REFERENCES seats(seat_id) ON DELETE CASCADE,
    UNIQUE KEY uq_booked_seat (seat_id)
);

INSERT INTO movies (title, genre, duration_minutes) VALUES
('Avengers: Endgame', 'Action', 181),
('Interstellar', 'Sci-Fi', 169),
('3 Idiots', 'Comedy-Drama', 170);

INSERT INTO shows (movie_id, show_date, show_time, screen_name) VALUES
(1, '2026-04-02', '10:00:00', 'Screen 1'),
(1, '2026-04-02', '18:00:00', 'Screen 1'),
(2, '2026-04-02', '13:30:00', 'Screen 2'),
(2, '2026-04-03', '19:15:00', 'Screen 2'),
(3, '2026-04-02', '16:00:00', 'Screen 3'),
(3, '2026-04-03', '11:00:00', 'Screen 3');

DELIMITER $$

CREATE PROCEDURE generate_seats_for_show(IN p_show_id INT)
BEGIN
    DECLARE row_index INT DEFAULT 1;
    DECLARE seat_number INT;
    DECLARE row_label CHAR(1);
    DECLARE zone_name VARCHAR(20);
    DECLARE seat_price DECIMAL(10,2);

    WHILE row_index <= 6 DO
        SET seat_number = 1;
        SET row_label = CHAR(64 + row_index);

        IF row_index <= 2 THEN
            SET zone_name = 'UPPER';
            SET seat_price = 15.00;
        ELSEIF row_index <= 4 THEN
            SET zone_name = 'MIDDLE';
            SET seat_price = 10.00;
        ELSE
            SET zone_name = 'LOWER';
            SET seat_price = 7.00;
        END IF;

        WHILE seat_number <= 8 DO
            INSERT INTO seats (show_id, seat_label, zone, price)
            VALUES (p_show_id, CONCAT(row_label, seat_number), zone_name, seat_price);
            SET seat_number = seat_number + 1;
        END WHILE;

        SET row_index = row_index + 1;
    END WHILE;
END $$

DELIMITER ;

CALL generate_seats_for_show(1);
CALL generate_seats_for_show(2);
CALL generate_seats_for_show(3);
CALL generate_seats_for_show(4);
CALL generate_seats_for_show(5);
CALL generate_seats_for_show(6);

DROP PROCEDURE generate_seats_for_show;

SELECT 'Database setup completed successfully' AS status;
