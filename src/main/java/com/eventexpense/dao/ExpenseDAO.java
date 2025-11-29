package com.eventexpense.dao;

import com.eventexpense.model.Expense;
import com.eventexpense.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
    public List<Expense> getAllExpenses() throws SQLException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses ORDER BY expense_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Expense expense = new Expense();
                expense.setExpenseId(rs.getInt("expense_id"));
                expense.setEventId(rs.getInt("event_id"));
                expense.setExpenseName(rs.getString("expense_name"));
                expense.setAmount(rs.getDouble("amount"));
                expense.setCategory(rs.getString("category"));
                expense.setExpenseDate(rs.getDate("expense_date"));
                expense.setDescription(rs.getString("description"));
                expense.setCreatedAt(rs.getDate("created_at"));
                expenses.add(expense);
            }
        }
        return expenses;
    }

    public List<Expense> getExpensesByEventId(int eventId) throws SQLException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE event_id = ? ORDER BY expense_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Expense expense = new Expense();
                    expense.setExpenseId(rs.getInt("expense_id"));
                    expense.setEventId(rs.getInt("event_id"));
                    expense.setExpenseName(rs.getString("expense_name"));
                    expense.setAmount(rs.getDouble("amount"));
                    expense.setCategory(rs.getString("category"));
                    expense.setExpenseDate(rs.getDate("expense_date"));
                    expense.setDescription(rs.getString("description"));
                    expense.setCreatedAt(rs.getDate("created_at"));
                    expenses.add(expense);
                }
            }
        }
        return expenses;
    }

    public Expense getExpenseById(int expenseId) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE expense_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, expenseId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Expense expense = new Expense();
                    expense.setExpenseId(rs.getInt("expense_id"));
                    expense.setEventId(rs.getInt("event_id"));
                    expense.setExpenseName(rs.getString("expense_name"));
                    expense.setAmount(rs.getDouble("amount"));
                    expense.setCategory(rs.getString("category"));
                    expense.setExpenseDate(rs.getDate("expense_date"));
                    expense.setDescription(rs.getString("description"));
                    expense.setCreatedAt(rs.getDate("created_at"));
                    return expense;
                }
            }
        }
        return null;
    }

    public boolean createExpense(Expense expense) throws SQLException {
        String sql = "INSERT INTO expenses (event_id, expense_name, amount, category, expense_date, description) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, expense.getEventId());
            stmt.setString(2, expense.getExpenseName());
            stmt.setDouble(3, expense.getAmount());
            stmt.setString(4, expense.getCategory());
            stmt.setDate(5, expense.getExpenseDate());
            stmt.setString(6, expense.getDescription());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateExpense(Expense expense) throws SQLException {
        String sql = "UPDATE expenses SET event_id = ?, expense_name = ?, amount = ?, category = ?, expense_date = ?, description = ? WHERE expense_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, expense.getEventId());
            stmt.setString(2, expense.getExpenseName());
            stmt.setDouble(3, expense.getAmount());
            stmt.setString(4, expense.getCategory());
            stmt.setDate(5, expense.getExpenseDate());
            stmt.setString(6, expense.getDescription());
            stmt.setInt(7, expense.getExpenseId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteExpense(int expenseId) throws SQLException {
        String sql = "DELETE FROM expenses WHERE expense_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, expenseId);
            return stmt.executeUpdate() > 0;
        }
    }

    public double getTotalExpensesByEventId(int eventId) throws SQLException {
        String sql = "SELECT SUM(amount) as total FROM expenses WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total");
                }
            }
        }
        return 0.0;
    }
}

