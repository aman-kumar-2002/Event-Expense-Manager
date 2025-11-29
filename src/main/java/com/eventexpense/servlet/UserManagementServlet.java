package com.eventexpense.servlet;

import com.eventexpense.dao.UserDAO;
import com.eventexpense.model.User;
import com.eventexpense.util.AuthUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/users/*")
public class UserManagementServlet extends HttpServlet {
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (!AuthUtil.isLoggedIn(session)) {
            response.sendRedirect("login");
            return;
        }

        if (!AuthUtil.isAdmin(session)) {
            response.sendRedirect("dashboard?error=Access denied. Admin only.");
            return;
        }

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            try {
                request.setAttribute("users", userDAO.getAllUsers());
                request.getRequestDispatcher("/users.jsp").forward(request, response);
            } catch (SQLException e) {
                request.setAttribute("error", "Error loading users");
                request.getRequestDispatcher("/users.jsp").forward(request, response);
            }
        } else if (pathInfo.equals("/new")) {
            request.getRequestDispatcher("/userForm.jsp").forward(request, response);
        } else if (pathInfo.startsWith("/edit/")) {
            try {
                int userId = Integer.parseInt(pathInfo.substring(6));
                User user = userDAO.getUserById(userId);
                if (user != null) {
                    request.setAttribute("user", user);
                    request.getRequestDispatcher("/userForm.jsp").forward(request, response);
                } else {
                    response.sendRedirect("../users");
                }
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../users");
            }
        } else if (pathInfo.startsWith("/delete/")) {
            try {
                int userId = Integer.parseInt(pathInfo.substring(8));
                String currentUsername = (String) session.getAttribute("username");
                User currentUser = userDAO.getUserByUsername(currentUsername);
                if (currentUser != null && currentUser.getUserId() == userId) {
                    response.sendRedirect("../users?error=Cannot delete your own account");
                    return;
                }
                User userToDelete = userDAO.getUserById(userId);
                if (userToDelete != null && "admin".equalsIgnoreCase(userToDelete.getRole())) {
                    int adminCount = 0;
                    for (User u : userDAO.getAllUsers()) {
                        if ("admin".equalsIgnoreCase(u.getRole())) {
                            adminCount++;
                        }
                    }
                    if (adminCount <= 1) {
                        response.sendRedirect("../users?error=Cannot delete the last admin");
                        return;
                    }
                }
                userDAO.deleteUser(userId);
                response.sendRedirect("../users");
            } catch (NumberFormatException | SQLException e) {
                response.sendRedirect("../users");
            }
        } else {
            response.sendRedirect("../users");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (!AuthUtil.isLoggedIn(session)) {
            response.sendRedirect("login");
            return;
        }

        if (!AuthUtil.isAdmin(session)) {
            response.sendRedirect("dashboard?error=Access denied. Admin only.");
            return;
        }

        try {
            User user = new User();
            String userIdStr = request.getParameter("userId");
            if (userIdStr != null && !userIdStr.isEmpty()) {
                user.setUserId(Integer.parseInt(userIdStr));
            }
            user.setUsername(request.getParameter("username"));
            user.setPassword(request.getParameter("password"));
            user.setEmail(request.getParameter("email"));
            user.setRole(request.getParameter("role"));

            if (user.getUserId() > 0) {
                userDAO.updateUser(user);
            } else {
                if (userDAO.getUserByUsername(user.getUsername()) != null) {
                    request.setAttribute("error", "Username already exists");
                    request.setAttribute("user", user);
                    request.getRequestDispatcher("/userForm.jsp").forward(request, response);
                    return;
                }
                userDAO.createUser(user);
            }
            response.sendRedirect("users");
        } catch (SQLException e) {
            request.setAttribute("error", "Error saving user");
            request.getRequestDispatcher("/userForm.jsp").forward(request, response);
        }
    }
}

