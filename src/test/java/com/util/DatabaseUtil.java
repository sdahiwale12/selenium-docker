package com.util;

import com.tests.flightreservation.model.FlightReservationTestData;
import com.tests.vendorportal.model.VendorPortalTestData;

import java.sql.*;


public class DatabaseUtil {

    public static FlightReservationTestData getFlightReservationTestData(String testCaseId) {
        String sql = "SELECT first_name, last_name, email, password, street, city, zip, passengers_count, expected_price " +
                "FROM flight_reservation WHERE test_case_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, testCaseId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new FlightReservationTestData(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("street"),
                        rs.getString("city"),
                        rs.getString("zip"),
                        rs.getString("passengers_count"),
                        rs.getString("expected_price")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load test data: " + testCaseId, e);
        }
        throw new RuntimeException("Test case not found: " + testCaseId);
    }

    public static VendorPortalTestData getVendorPortalTestData(String testCaseId) {
        String sql = "SELECT username, password, monthly_earning, annual_earning, profit_margin, available_inventory, search_keyword, search_results_count " +
                "FROM vendor_portal WHERE test_case_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, testCaseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new VendorPortalTestData(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("monthly_earning"),
                        rs.getString("annual_earning"),
                        rs.getString("profit_margin"),
                        rs.getString("available_inventory"),
                        rs.getString("search_keyword"),
                        rs.getInt("search_results_count")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load test data: " + testCaseId, e);
        }
        throw new RuntimeException("Test case not found: " + testCaseId);
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                ConfigReader.get("db.url"),
                ConfigReader.get("db.username"),
                ConfigReader.get("db.password")
        );
    }
}
