<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ticket.system.model.Ticket" %>
<%@ page import="com.ticket.system.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String action = request.getParameter("action");
    List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");
%>

<!DOCTYPE html>
<html>
<head>
    <title>User Home</title>
    <meta charset="UTF-8">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            min-height: 100vh;
            padding-top: 70px;
            padding-bottom: 80px;
            background: #f3f4f6;
        }

        /* ---------- HEADER ---------- */
        header {
            width: 100%;
            height: 60px;
            background: linear-gradient(90deg, #1f2937, #374151);
            color: white;
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding: 0 30px;
            position: fixed;
            top: 0;
            left: 0;
        }

        header a {
            color: #93c5fd;
            text-decoration: none;
            margin-left: 10px;
        }

        /* ---------- MAIN SECTION ---------- */
        .main-container {
            width: 85%;
            margin: 40px auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: white;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 0 15px rgba(0,0,0,0.15);
        }

        .content-left {
            width: 50%;
        }

        .content-left h1 {
            margin-bottom: 15px;
            color: #1f2937;
        }

        .content-left p {
            margin-bottom: 20px;
            color: #4b5563;
        }

        .content-left a {
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .image-right {
            width: 45%;
            text-align: center;
        }

        .image-right img {
            max-width: 100%;
        }

        /* ---------- TABLE ---------- */
        table {
            width: 80%;
            margin: 40px auto;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            padding: 10px;
            border: 1px solid #ccc;
            text-align: center;
        }

        th {
            background: #1f2937;
            color: white;
        }

        /* ---------- STATUS COLORS ---------- */
        .status-open,
        .status-inprogress {
            color: #16a34a; /* green */
            font-weight: bold;
        }

        .status-escalated {
            color: #f59e0b; /* orange */
            font-weight: bold;
        }

        .status-resolved {
            color: #2563eb; /* BLUE */
            font-weight: bold;
        }

        .status-closed {
            color: #dc2626; /* red */
            font-weight: bold;
        }

        /* ---------- BACK TO LOGIN ---------- */
        .back-login {
            text-align: center;
            margin-top: 20px;
        }

        .back-login a {
            padding: 10px 20px;
            background: #6b7280;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        /* ---------- FOOTER ---------- */
        footer {
            width: 100%;
            height: 45px;
            background: #111827;
            color: #d1d5db;
            position: fixed;
            bottom: 0;
            left: 0;
            display: flex;
            align-items: center;
            justify-content: center;
        }
    </style>
</head>

<body>

<!-- ===== HEADER ===== -->
<header>
    <div>ABC Company</div>
    <div>
        Welcome, <b><%= user.getUsername() %></b> |
        <a href="<%= request.getContextPath() %>/userHome">Home</a> |
        <a href="<%= request.getContextPath() %>/userHome?action=viewTickets">Ticket Status</a> |
        <a href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</header>

<!-- ================= MAIN SECTION ================= -->
<% if (action == null) { %>

<div class="main-container">
    <div class="content-left">
        <h1>Welcome to Smart Complaint & Ticket Resolution System</h1>
        <p>
            Manage and resolve IT support tickets efficiently with our
            smart and user-friendly platform.
        </p>
        <a href="<%= request.getContextPath() %>/raiseComplaint.jsp">
            Raise New Ticket
        </a>
    </div>

    <div class="image-right">
        <img src="image/homepage.png" alt="System Illustration">
    </div>
</div>

<% } %>

<!-- ================= TICKET STATUS ================= -->
<% if ("viewTickets".equals(action) && tickets != null && !tickets.isEmpty()) { %>

<h2 style="text-align:center;">My Ticket Status</h2>

<table>
    <tr>
        <th>Ticket ID</th>
        <th>Issue</th>
        <th>Category</th>
        <th>Status</th>
    </tr>

    <% 
        for (Ticket t : tickets) {

            String statusClass = "";

            if ("OPEN".equalsIgnoreCase(t.getStatus())) {
                statusClass = "status-open";
            } else if ("IN_PROGRESS".equalsIgnoreCase(t.getStatus())) {
                statusClass = "status-inprogress";
            } else if ("ESCALATED".equalsIgnoreCase(t.getStatus())) {
                statusClass = "status-escalated";
            } else if ("RESOLVED".equalsIgnoreCase(t.getStatus())) {
                statusClass = "status-resolved";
            } else if ("CLOSED".equalsIgnoreCase(t.getStatus())) {
                statusClass = "status-closed";
            }
    %>
    <tr>
        <td><%= t.getTicketId() %></td>
        <td><%= t.getIssue() %></td>
        <td><%= t.getCategory() %></td>

        <!-- STATUS WITH COLOR -->
        <td class="<%= statusClass %>">
            <%= t.getStatus() %>
        </td>
    </tr>
    <% } %>
</table>

<div class="back-login">
    <a href="login.jsp">Back to Login</a>
</div>

<% } %>

<!-- ===== FOOTER ===== -->
<footer>
    © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
</footer>

</body>
</html>
