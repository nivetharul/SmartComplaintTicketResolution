package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/resolveTicket")
public class EngineerResolveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1️⃣ Get existing session
        HttpSession session = req.getSession(false);

        // 2️⃣ Validate login
        if (session == null || session.getAttribute("engineer") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        // 3️⃣ Get logged engineer
        String engineer = (String) session.getAttribute("engineer");

        // 4️⃣ Read ticket ID safely
        String ticketIdStr = req.getParameter("ticketId");

        if (ticketIdStr == null || ticketIdStr.isEmpty()) {
            res.sendRedirect("engineerDashboard");
            return;
        }

        int ticketId = Integer.parseInt(ticketIdStr);

        try {
            // 5️⃣ Resolve ticket ONLY if assigned to this engineer
            TicketDAO dao = new TicketDAO();
            dao.resolveTicket(ticketId, engineer);

            // 6️⃣ Redirect back to dashboard (BEST PRACTICE)
            res.sendRedirect("engineerDashboard");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.jsp");
        }
    }
}
