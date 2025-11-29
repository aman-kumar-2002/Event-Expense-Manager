package com.eventexpense.servlet;

import com.eventexpense.dao.EventDAO;
import com.eventexpense.model.Event;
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

@WebServlet("/events/*")
public class EventServlet extends HttpServlet {
    private EventDAO eventDAO;

    @Override
    public void init() throws ServletException {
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
                request.setAttribute("events", eventDAO.getAllEvents());
                request.getRequestDispatcher("/events.jsp").forward(request, response);
            } catch (SQLException e) {
                request.setAttribute("error", "Error loading events");
                request.getRequestDispatcher("/events.jsp").forward(request, response);
            }
        } else if (pathInfo.equals("/new")) {
            request.getRequestDispatcher("/eventForm.jsp").forward(request, response);
        } else if (pathInfo.startsWith("/edit/")) {
            try {
                int eventId = Integer.parseInt(pathInfo.substring(6));
                Event event = eventDAO.getEventById(eventId);
                if (event != null) {
                    request.setAttribute("event", event);
                    request.getRequestDispatcher("/eventForm.jsp").forward(request, response);
                } else {
                    response.sendRedirect("../events");
                }
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../events");
            }
        } else if (pathInfo.startsWith("/delete/")) {
            if (!AuthUtil.isAdmin(session)) {
                response.sendRedirect("../events?error=Access denied. Only admins can delete events.");
                return;
            }
            try {
                int eventId = Integer.parseInt(pathInfo.substring(8));
                eventDAO.deleteEvent(eventId);
                response.sendRedirect("../events");
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../events");
            }
        } else {
            response.sendRedirect("../events");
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
            Event event = new Event();
            String eventIdStr = request.getParameter("eventId");
            if (eventIdStr != null && !eventIdStr.isEmpty()) {
                event.setEventId(Integer.parseInt(eventIdStr));
            }
            event.setEventName(request.getParameter("eventName"));
            event.setEventDate(Date.valueOf(request.getParameter("eventDate")));
            event.setDepartment(request.getParameter("department"));
            event.setDescription(request.getParameter("description"));
            String budgetStr = request.getParameter("totalBudget");
            event.setTotalBudget(budgetStr != null && !budgetStr.isEmpty() ? Double.parseDouble(budgetStr) : 0.0);

            if (event.getEventId() > 0) {
                eventDAO.updateEvent(event);
            } else {
                eventDAO.createEvent(event);
            }
            response.sendRedirect("events");
        } catch (SQLException e) {
            request.setAttribute("error", "Error saving event");
            request.getRequestDispatcher("/eventForm.jsp").forward(request, response);
        }
    }
}

