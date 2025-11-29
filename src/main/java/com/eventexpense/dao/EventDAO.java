package com.eventexpense.dao;

import com.eventexpense.model.Event;
import com.eventexpense.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {
    public List<Event> getAllEvents() throws SQLException {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY event_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setEventDate(rs.getDate("event_date"));
                event.setDepartment(rs.getString("department"));
                event.setDescription(rs.getString("description"));
                event.setTotalBudget(rs.getDouble("total_budget"));
                event.setCreatedAt(rs.getDate("created_at"));
                events.add(event);
            }
        }
        return events;
    }

    public Event getEventById(int eventId) throws SQLException {
        String sql = "SELECT * FROM events WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Event event = new Event();
                    event.setEventId(rs.getInt("event_id"));
                    event.setEventName(rs.getString("event_name"));
                    event.setEventDate(rs.getDate("event_date"));
                    event.setDepartment(rs.getString("department"));
                    event.setDescription(rs.getString("description"));
                    event.setTotalBudget(rs.getDouble("total_budget"));
                    event.setCreatedAt(rs.getDate("created_at"));
                    return event;
                }
            }
        }
        return null;
    }

    public boolean createEvent(Event event) throws SQLException {
        String sql = "INSERT INTO events (event_name, event_date, department, description, total_budget) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, event.getEventName());
            stmt.setDate(2, event.getEventDate());
            stmt.setString(3, event.getDepartment());
            stmt.setString(4, event.getDescription());
            stmt.setDouble(5, event.getTotalBudget());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateEvent(Event event) throws SQLException {
        String sql = "UPDATE events SET event_name = ?, event_date = ?, department = ?, description = ?, total_budget = ? WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, event.getEventName());
            stmt.setDate(2, event.getEventDate());
            stmt.setString(3, event.getDepartment());
            stmt.setString(4, event.getDescription());
            stmt.setDouble(5, event.getTotalBudget());
            stmt.setInt(6, event.getEventId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteEvent(int eventId) throws SQLException {
        String sql = "DELETE FROM events WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            return stmt.executeUpdate() > 0;
        }
    }
}

