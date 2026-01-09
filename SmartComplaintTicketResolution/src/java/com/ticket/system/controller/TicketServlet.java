package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import com.ticket.system.model.Ticket;
import com.ticket.system.model.User;
import com.ticket.system.service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/raiseTicket")
public class TicketServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        /* ===============================
           🔐 SESSION CHECK
           =============================== */
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        /* ===============================
           📥 INPUT
           =============================== */
        String category = req.getParameter("category");
        String issue = req.getParameter("issue");

        /* ===============================
           ✅ VALIDATION
           =============================== */
        if (category == null || category.trim().isEmpty()
                || issue == null || issue.trim().isEmpty()) {
            res.sendRedirect(req.getContextPath() + "/raiseComplaint.jsp?error=invalid");
            return;
        }

        /* ===============================
           🎯 BUSINESS LOGIC
           =============================== */
        TicketService service = new TicketService();
        Ticket ticket = new Ticket();

        ticket.setUserId(user.getUserId());
        ticket.setCategory(category);
        ticket.setIssue(issue);

        String priority = service.getPriority(category);
        ticket.setPriority(priority);
        ticket.setSlaHours(service.getSLA(priority));

        /* ===============================
           💾 DATABASE SAVE
           =============================== */
        TicketDAO dao = new TicketDAO();
        boolean created = dao.createTicket(ticket);

        if (created) {
            res.sendRedirect(req.getContextPath() + "/ticketSuccess.jsp");
        } else {
            res.sendRedirect(req.getContextPath() + "/raiseComplaint.jsp?error=db");
        }
    }
}
