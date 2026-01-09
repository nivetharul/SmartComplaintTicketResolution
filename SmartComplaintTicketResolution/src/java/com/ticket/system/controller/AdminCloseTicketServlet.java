package com.ticket.system.controller;

import com.ticket.system.model.User;
import com.ticket.system.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/adminCloseTicket")
public class AdminCloseTicketServlet extends HttpServlet {

    private final TicketService ticketService = new TicketService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1️⃣ SESSION CHECK
        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 2️⃣ ROLE CHECK
        User admin = (User) session.getAttribute("user");
        if (admin == null || !"ADMIN".equalsIgnoreCase(admin.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/unauthorized.jsp");
            return;
        }

        // 3️⃣ GET TICKET ID
        String ticketIdStr = req.getParameter("ticketId");
        if (ticketIdStr == null || ticketIdStr.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/adminDashboard?error=invalidTicket");
            return;
        }

        int ticketId;
        try {
            ticketId = Integer.parseInt(ticketIdStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/adminDashboard?error=invalidId");
            return;
        }

        // 4️⃣ CLOSE TICKET
        boolean isClosed = ticketService.closeTicketByAdmin(ticketId);
        System.out.println("Ticket close result = " + isClosed);

        // 5️⃣ REDIRECT BACK TO DASHBOARD
        if (isClosed) {
            resp.sendRedirect(req.getContextPath() + "/adminDashboard?msg=closed");
        } else {
            resp.sendRedirect(req.getContextPath() + "/adminDashboard?error=failed");
        }
    }
}
