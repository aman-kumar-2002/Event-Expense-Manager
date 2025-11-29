package com.eventexpense.util;

import javax.servlet.http.HttpSession;

public class AuthUtil {
    public static boolean isAdmin(HttpSession session) {
        if (session == null) {
            return false;
        }
        String role = (String) session.getAttribute("role");
        return "admin".equalsIgnoreCase(role);
    }

    public static boolean isLoggedIn(HttpSession session) {
        if (session == null) {
            return false;
        }
        return session.getAttribute("username") != null;
    }
}

