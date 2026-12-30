
package com.dealership;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {

    // ADD CAR
    public void addCar(Car car) throws SQLException {

        String sql = """
            INSERT INTO cars
            (brand, model, year, registration_number, price, status)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getYear());
            ps.setString(4, car.getRegistrationNumber());
            ps.setDouble(5, car.getPrice());
            ps.setString(6, car.getStatus());

            ps.executeUpdate();
        }
    }

    // VIEW ALL CARS
    public List<Car> getAllCars() throws SQLException {

        List<Car> cars = new ArrayList<>();

        String sql = "SELECT * FROM cars ORDER BY car_id ASC";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                cars.add(new Car(
                    rs.getInt("car_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getString("registration_number"),
                    rs.getDouble("price"),
                    rs.getString("status")
                ));
            }
        }

        return cars;
    }

    // UPDATE CAR
    public void updateCar(Car car) throws SQLException {

        String sql = """
            UPDATE cars SET
            brand=?, model=?, year=?,
            registration_number=?, price=?, status=?
            WHERE car_id=?
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getYear());
            ps.setString(4, car.getRegistrationNumber());
            ps.setDouble(5, car.getPrice());
            ps.setString(6, car.getStatus());
            ps.setInt(7, car.getCarId());

            ps.executeUpdate();
        }
    }

    // DELETE CAR
    public void deleteCar(int id) throws SQLException {

        String sql = "DELETE FROM cars WHERE car_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }

    // SEARCH CAR
    public List<Car> searchCars(String keyword)
            throws SQLException {

        List<Car> cars = new ArrayList<>();

        String sql = """
            SELECT * FROM cars
            WHERE brand LIKE ?
            OR model LIKE ?
            OR registration_number LIKE ?
            ORDER BY car_id DESC
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    cars.add(new Car(
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getString("registration_number"),
                        rs.getDouble("price"),
                        rs.getString("status")
                    ));
                }
            }
        }

        return cars;
    }
}
