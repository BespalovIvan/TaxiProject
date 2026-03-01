package com.bespalov.taxi.repository;

import com.bespalov.taxi.config.ConnectDb;
import com.bespalov.taxi.domain.Driver;
import com.bespalov.taxi.domain.Order;
import com.bespalov.taxi.dto.ShiftReportDto;
import com.bespalov.taxi.dto.ShiftSummaryDto;
import com.bespalov.taxi.exceptions.DbException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DbReportRepository implements ReportRepository {
    private final ConnectDb connectDb;
    private static final String SELECT_HISTORY_BY_ID = """
            SELECT d.first_name, d.last_name, sr.shift_date, sr.orders_count, sr.total_revenue
            FROM drivers d
            JOIN shift_reports sr ON d.id = sr.driver_id WHERE d.id = ?
            """;
    private static final String INSERT_SHIFT_REPORT =
            "INSERT INTO shift_reports (orders_count, total_revenue,driver_id) VALUES (?,?,?)";
    private static final String INSERT_ORDER_HISTORY =
            "INSERT INTO orders_history (shift_id,destination,fare_type,price) VALUES (?,?,?,?)";
    private static final String SELECT_DRIVER_BY_ID = "SELECT * FROM drivers WHERE id = ?";
    private static final String INSERT_DRIVERS = "INSERT INTO drivers (first_name,last_name) VALUES (?,?)";

    public DbReportRepository(ConnectDb connectDb) {
        this.connectDb = connectDb;
    }

    @Override
    public List<ShiftReportDto> getHistoryOrdersByDriverId(int driverId) {
        List<ShiftReportDto> reports = new ArrayList<>();
        try (Connection conn = connectDb.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(SELECT_HISTORY_BY_ID)) {
            preparedStatement.setInt(1, driverId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    reports.add(new ShiftReportDto(
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getTimestamp("shift_date").toLocalDateTime(),
                            resultSet.getInt("orders_count"),
                            resultSet.getInt("total_revenue")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new DbException("Ошибка при выводе из БД");
        }
        return reports;
    }

    @Override
    public void saveHistory(ShiftSummaryDto shiftSummaryDto) {
        List<Order> orders = shiftSummaryDto.getOrders();
        int totalRevenue = shiftSummaryDto.getOrders().stream().mapToInt(Order::getPrice).sum();
        try (Connection conn = connectDb.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(INSERT_SHIFT_REPORT,
                     Statement.RETURN_GENERATED_KEYS); PreparedStatement preparedStatementOrderHistory =
                     conn.prepareStatement(INSERT_ORDER_HISTORY)) {
            conn.setAutoCommit(false);
            preparedStatement.setInt(1, shiftSummaryDto.getOrders().size());
            preparedStatement.setInt(2, totalRevenue);
            preparedStatement.setInt(3, shiftSummaryDto.getDriverId());
            preparedStatement.executeUpdate();
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int shiftId = generatedKeys.getInt(1);
                for (Order order : orders) {
                    preparedStatementOrderHistory.setInt(1, shiftId);
                    preparedStatementOrderHistory.setString(2, order.getDestination());
                    preparedStatementOrderHistory.setString(3, order.getFareType().toString());
                    preparedStatementOrderHistory.setInt(4, order.getPrice());
                    preparedStatementOrderHistory.executeUpdate();
                }
            } else {
                throw new DbException("Смена не была создана!");
            }
            conn.commit();
        } catch (SQLException e) {
            throw new DbException("Ошибка при сохранении в БД");
        }
    }

    public Optional<Driver> getDriverById(int id) {
        try (Connection conn = connectDb.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(SELECT_DRIVER_BY_ID)
        ) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Driver(resultSet.getInt("id"),
                            resultSet.getString("first_name"), resultSet.getString("last_name")));
                }
            }

        } catch (SQLException e) {
            throw new DbException("Ошибка при получении данных из базы!");
        }
        return Optional.empty();
    }

    public int saveDriver(Driver driver) {
        int driverId = 0;
        try (Connection conn = connectDb.getConnection();
             PreparedStatement preparedStatement =
                     conn.prepareStatement(INSERT_DRIVERS, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, driver.getFirstName());
            preparedStatement.setString(2, driver.getLastName());
            preparedStatement.executeUpdate();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                driverId = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            throw new DbException("Не удалось сохранить водителя в базу!");
        }
        return driverId;
    }
}