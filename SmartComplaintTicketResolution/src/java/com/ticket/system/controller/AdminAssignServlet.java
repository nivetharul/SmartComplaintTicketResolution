package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/assignEngineer")
public class AdminAssignServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int ticketId = Integer.parseInt(req.getParameter("ticketId"));
        String engineerName = req.getParameter("engineerName"); // FIXED

        try {
            new TicketDAO().assignEngineer(ticketId, engineerName);
            res.sendRedirect("adminDashboard");
        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.jsp");
        }
    }
}
