package com.ticket.system.controller;

import com.ticket.system.dao.TicketDAO;
import com.ticket.system.model.Ticket;
import com.ticket.system.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/userHome")
public class UserHomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        String action = req.getParameter("action");

        if ("viewTickets".equals(action)) {
            try {
                TicketDAO dao = new TicketDAO();
                List<Ticket> tickets =
                        dao.getTicketsByUserId(user.getUserId());

                req.setAttribute("tickets", tickets);

            } catch (Exception e) {
                e.printStackTrace();   // for debugging
                req.setAttribute("error", "Unable to load tickets");
            }
        }

        req.getRequestDispatcher("userHome.jsp").forward(req, res);
    }
}
