package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import com.ticket.system.model.Ticket;
import com.ticket.system.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // 🔐 Session check
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 🛡 Role check
        User user = (User) session.getAttribute("user");
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/unauthorized.jsp");
            return;
        }

        // ✅ Fetch tickets
        TicketDAO dao = new TicketDAO();
        List<Ticket> tickets = dao.getAllTickets();

        // 🔍 Debug (VERY IMPORTANT)
        System.out.println("✅ AdminDashboardServlet → Tickets count = " + tickets.size());

        // 📦 Send to JSP
        req.setAttribute("tickets", tickets);
        req.getRequestDispatcher("/adminDashboard.jsp").forward(req, res);
    }
}
