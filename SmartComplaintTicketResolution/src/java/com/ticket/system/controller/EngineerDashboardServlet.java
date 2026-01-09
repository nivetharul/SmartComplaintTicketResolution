package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import com.ticket.system.model.Ticket;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/engineerDashboard")
public class EngineerDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1️⃣ Get existing session (DO NOT CREATE NEW)
        HttpSession session = req.getSession(false);

        // 2️⃣ Check engineer login
        if (session == null || session.getAttribute("engineer") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        // 3️⃣ Get logged-in engineer username
        String engineer = (String) session.getAttribute("engineer");

        // 4️⃣ Fetch assigned tickets
        TicketDAO dao = new TicketDAO();
        List<Ticket> tickets = dao.getTicketsByEngineer(engineer);

        // 5️⃣ Set attributes for JSP
        req.setAttribute("tickets", tickets);
        req.setAttribute("engineer", engineer);

        // 6️⃣ Forward to JSP
        req.getRequestDispatcher("engineerDashboard.jsp")
           .forward(req, res);
    }
}
