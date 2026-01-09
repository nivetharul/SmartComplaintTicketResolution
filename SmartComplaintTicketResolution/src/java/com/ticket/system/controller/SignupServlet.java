package com.ticket.system.controller;

import com.ticket.system.dao.UserDAO;
import com.ticket.system.model.User;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Check if user already exists
        if (UserDAO.isUserExists(username)) {
            response.sendRedirect("signup.jsp?error=exists");
        } else {
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(role);

            UserDAO.saveUser(user);
            response.sendRedirect("login.jsp?msg=registered");
        }
    }
}
