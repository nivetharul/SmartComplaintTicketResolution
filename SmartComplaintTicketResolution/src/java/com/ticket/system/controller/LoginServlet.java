package com.ticket.system.controller;

import com.ticket.system.dao.UserDAO;
import com.ticket.system.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            User user = new UserDAO().validateUser(username, password);

            if (user != null) {

                HttpSession session = req.getSession();
                session.setAttribute("user", user); // store full user object

                String role = user.getRole();

                if ("USER".equalsIgnoreCase(role)) {

                    // USER → JSP is OK
                    res.sendRedirect(req.getContextPath() + "/userHome.jsp");

                }
                else if ("ADMIN".equalsIgnoreCase(role)) {

                    // ✅ ADMIN → MUST GO TO SERVLET
                    session.setAttribute("admin", user.getUsername());

                    // 🔥 MAIN FIX
                    res.sendRedirect(req.getContextPath() + "/adminDashboard");

                }
                else if ("ENGINEER".equalsIgnoreCase(role)) {

                    session.setAttribute("engineer", user.getUsername());

                    // ENGINEER → SERVLET
                    res.sendRedirect(req.getContextPath() + "/engineerDashboard");

                }
                else {
                    res.sendRedirect(req.getContextPath() + "/login.jsp?error=invalid");
                }

            } else {
                res.sendRedirect(req.getContextPath() + "/login.jsp?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect(req.getContextPath() + "/login.jsp?error=invalid");
        }
    }
}
