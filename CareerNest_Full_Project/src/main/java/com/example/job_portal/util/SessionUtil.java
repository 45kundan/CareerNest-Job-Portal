package com.example.job_portal.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/** Utilities for reading and validating the authenticated HTTP session. */
public final class SessionUtil {

    private SessionUtil() {
    }

    public static Long userId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        Object value = session == null ? null : session.getAttribute("userId");
        if (!(value instanceof Number number)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please login");
        }
        return number.longValue();
    }

    public static void role(HttpServletRequest request, String expectedRole) {
        HttpSession session = request.getSession(false);
        if (session == null || !expectedRole.equals(session.getAttribute("userRole"))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }
    }
}
