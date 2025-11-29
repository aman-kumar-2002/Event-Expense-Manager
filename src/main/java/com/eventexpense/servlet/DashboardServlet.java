package com.eventexpense.servlet;

import com.eventexpense.dao.EventDAO;
import com.eventexpense.dao.ExpenseDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private EventDAO eventDAO;
    private ExpenseDAO expenseDAO;

    @Override
    public void init() throws ServletException {
        eventDAO = new EventDAO();
        expenseDAO = new ExpenseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            request.setAttribute("events", eventDAO.getAllEvents());
            request.setAttribute("expenses", expenseDAO.getAllExpenses());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error loading dashboard data");
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
}

