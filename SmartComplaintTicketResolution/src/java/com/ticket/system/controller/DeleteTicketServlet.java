package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "DeleteTicketServlet", urlPatterns = {"/deleteTicket"})
public class DeleteTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ticketIdStr = request.getParameter("ticketId");

        if (ticketIdStr != null) {
            try {
                int ticketId = Integer.parseInt(ticketIdStr);

                TicketDAO dao = new TicketDAO();
                dao.deleteTicket(ticketId);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        response.sendRedirect(request.getContextPath() + "/adminDashboard");
    }
}
