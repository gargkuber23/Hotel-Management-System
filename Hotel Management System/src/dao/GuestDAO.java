package dao;

import model.Guest;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuestDAO {
    public void addGuest(Guest guest) throws SQLException {
        String sql = "INSERT INTO Guests (name, phone, email, address) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getPhone());
            stmt.setString(3, guest.getEmail());
            stmt.setString(4, guest.getAddress());
            stmt.executeUpdate();
        }
    }

    public Guest getGuest(int guestId) throws SQLException {
        String sql = "SELECT * FROM Guests WHERE guest_id = ?";
        Guest guest = null;
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, guestId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                guest = new Guest(
                        rs.getInt("guest_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                );
            }
        }
        return guest;
    }

    public void updateGuest(Guest guest) throws SQLException {
        String sql = "UPDATE Guests SET name = ?, phone = ?, email = ?, address = ? WHERE guest_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getPhone());
            stmt.setString(3, guest.getEmail());
            stmt.setString(4, guest.getAddress());
            stmt.setInt(5, guest.getGuestId());
            stmt.executeUpdate();
        }
    }

    public void deleteGuest(int guestId) throws SQLException {
        String sql = "DELETE FROM Guests WHERE guest_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, guestId);
            stmt.executeUpdate();
        }
    }

    public List<Guest> getAllGuests() throws SQLException {
        String sql = "SELECT * FROM Guests";
        List<Guest> guests = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                guests.add(new Guest(
                        rs.getInt("guest_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }
        }
        return guests;
    }
}
