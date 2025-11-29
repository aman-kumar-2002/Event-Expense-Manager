package com.eventexpense.servlet;

import com.eventexpense.dao.EventDAO;
import com.eventexpense.dao.ExpenseDAO;
import com.eventexpense.model.Expense;
import com.eventexpense.util.AuthUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet("/expenses/*")
public class ExpenseServlet extends HttpServlet {
    private ExpenseDAO expenseDAO;
    private EventDAO eventDAO;

    @Override
    public void init() throws ServletException {
        expenseDAO = new ExpenseDAO();
        eventDAO = new EventDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            try {
                String eventIdParam = request.getParameter("eventId");
                if (eventIdParam != null && !eventIdParam.isEmpty()) {
                    int eventId = Integer.parseInt(eventIdParam);
                    request.setAttribute("expenses", expenseDAO.getExpensesByEventId(eventId));
                    request.setAttribute("selectedEventId", eventId);
                } else {
                    request.setAttribute("expenses", expenseDAO.getAllExpenses());
                }
                request.setAttribute("events", eventDAO.getAllEvents());
                request.getRequestDispatcher("/expenses.jsp").forward(request, response);
            } catch (SQLException | NumberFormatException e) {
                request.setAttribute("error", "Error loading expenses");
                try {
                    request.setAttribute("expenses", expenseDAO.getAllExpenses());
                    request.setAttribute("events", eventDAO.getAllEvents());
                } catch (SQLException ex) {
                }
                request.getRequestDispatcher("/expenses.jsp").forward(request, response);
            }
        } else if (pathInfo.equals("/new")) {
            try {
                request.setAttribute("events", eventDAO.getAllEvents());
                request.getRequestDispatcher("/expenseForm.jsp").forward(request, response);
            } catch (SQLException e) {
                response.sendRedirect("../expenses");
            }
        } else if (pathInfo.startsWith("/edit/")) {
            try {
                int expenseId = Integer.parseInt(pathInfo.substring(6));
                Expense expense = expenseDAO.getExpenseById(expenseId);
                if (expense != null) {
                    request.setAttribute("expense", expense);
                    request.setAttribute("events", eventDAO.getAllEvents());
                    request.getRequestDispatcher("/expenseForm.jsp").forward(request, response);
                } else {
                    response.sendRedirect("../expenses");
                }
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../expenses");
            }
        } else if (pathInfo.startsWith("/delete/")) {
            if (!AuthUtil.isAdmin(session)) {
                response.sendRedirect("../expenses?error=Access denied. Only admins can delete expenses.");
                return;
            }
            try {
                int expenseId = Integer.parseInt(pathInfo.substring(8));
                expenseDAO.deleteExpense(expenseId);
                response.sendRedirect("../expenses");
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../expenses");
            }
        } else if (pathInfo.startsWith("/event/")) {
            try {
                int eventId = Integer.parseInt(pathInfo.substring(7));
                request.setAttribute("expenses", expenseDAO.getExpensesByEventId(eventId));
                request.setAttribute("events", eventDAO.getAllEvents());
                request.setAttribute("selectedEventId", eventId);
                request.getRequestDispatcher("/expenses.jsp").forward(request, response);
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../expenses");
            }
        } else {
            response.sendRedirect("../expenses");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }

        try {
            Expense expense = new Expense();
            String expenseIdStr = request.getParameter("expenseId");
            if (expenseIdStr != null && !expenseIdStr.isEmpty()) {
                expense.setExpenseId(Integer.parseInt(expenseIdStr));
            }
            expense.setEventId(Integer.parseInt(request.getParameter("eventId")));
            expense.setExpenseName(request.getParameter("expenseName"));
            expense.setAmount(Double.parseDouble(request.getParameter("amount")));
            expense.setCategory(request.getParameter("category"));
            expense.setExpenseDate(Date.valueOf(request.getParameter("expenseDate")));
            expense.setDescription(request.getParameter("description"));

            if (expense.getExpenseId() > 0) {
                expenseDAO.updateExpense(expense);
            } else {
                expenseDAO.createExpense(expense);
            }
            response.sendRedirect("expenses");
        } catch (SQLException e) {
            request.setAttribute("error", "Error saving expense");
            try {
                request.setAttribute("events", eventDAO.getAllEvents());
                request.getRequestDispatcher("/expenseForm.jsp").forward(request, response);
            } catch (SQLException ex) {
                response.sendRedirect("expenses");
            }
        }
    }
}

