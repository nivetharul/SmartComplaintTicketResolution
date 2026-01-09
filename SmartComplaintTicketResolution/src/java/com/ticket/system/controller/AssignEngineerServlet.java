package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/assignEngineer")
public class AssignEngineerServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Read parameters
        String ticketIdStr = req.getParameter("ticketId");
        String engineerName = req.getParameter("engineerName");

        // Validation
        if (ticketIdStr == null || ticketIdStr.isEmpty()
                || engineerName == null || engineerName.trim().isEmpty()) {

            res.sendRedirect(req.getContextPath()
                    + "/adminDashboard?error=InvalidInput");
            return;
        }

        int ticketId;

        try {
            ticketId = Integer.parseInt(ticketIdStr);
        } catch (NumberFormatException e) {
            res.sendRedirect(req.getContextPath()
                    + "/adminDashboard?error=InvalidTicketId");
            return;
        }

        try {
            TicketDAO dao = new TicketDAO();

            boolean assigned = dao.assignEngineer(ticketId, engineerName);

            if (assigned) {
                // Success
                res.sendRedirect(req.getContextPath()
                        + "/adminDashboard?success=EngineerAssigned");
            } else {
                // Assignment failed
                res.sendRedirect(req.getContextPath()
                        + "/adminDashboard?error=AssignmentFailed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath()
                    + "/error.jsp");
        }
    }

    // Block GET request
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                "GET method not supported");
    }
}
