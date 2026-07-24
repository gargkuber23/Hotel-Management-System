package dao;

import model.Room;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {
    public void addRoom(Room room) throws SQLException {
        String sql = "INSERT INTO Rooms (room_type, price_per_night, availability) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, room.getRoomType());
            stmt.setDouble(2, room.getPricePerNight());
            stmt.setBoolean(3, room.isAvailability());
            stmt.executeUpdate();
        }
    }

    public Room getRoom(int roomId) throws SQLException {
        String sql = "SELECT * FROM Rooms WHERE room_id = ?";
        Room room = null;
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, roomId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                room = new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_type"),
                        rs.getDouble("price_per_night"),
                        rs.getBoolean("availability")
                );
            }
        }
        return room;
    }

    public void updateRoom(Room room) throws SQLException {
        String sql = "UPDATE Rooms SET room_type = ?, price_per_night = ?, availability = ? WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, room.getRoomType());
            stmt.setDouble(2, room.getPricePerNight());
            stmt.setBoolean(3, room.isAvailability());
            stmt.setInt(4, room.getRoomId());
            stmt.executeUpdate();
        }
    }

    public void deleteRoom(int roomId) throws SQLException {
        String sql = "DELETE FROM Rooms WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, roomId);
            stmt.executeUpdate();
        }
    }

    public List<Room> getAllRooms() throws SQLException {
        String sql = "SELECT * FROM Rooms";
        List<Room> rooms = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add(new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_type"),
                        rs.getDouble("price_per_night"),
                        rs.getBoolean("availability")
                ));
            }
        }
        return rooms;
    }
}
