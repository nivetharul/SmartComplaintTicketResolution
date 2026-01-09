<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.ticket.system.model.Ticket" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Engineer Dashboard | Smart Ticket System</title>

    <style>
        * {
            box-sizing: border-box;
        }

        :root {
            --header-height: 60px;
            --footer-height: 55px;
        }

        body {
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            background-image: url("image/background.png");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            min-height: 100vh;
        }

        /* ===== HEADER ===== */
        header {
    height: 45px;              /* reduced height */
    background: linear-gradient(90deg, #1f2937, #374151);
    color: white;
    padding: 0 25px;           /* reduced padding */
    display: flex;
    align-items: center;
    justify-content: space-between;
    font-size: 16px;           /* smaller text */
    font-weight: bold;
}


        /* ===== CONTENT ===== */
        .content {
            min-height: calc(100vh - var(--header-height) - var(--footer-height));
            padding: 30px;
            padding-bottom: 90px;
        }

        .glass-box {
            background: rgba(255, 255, 255, 0.25);
            backdrop-filter: blur(12px);
            border-radius: 14px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
            padding: 25px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #111827;
        }

        /* ===== TABLE ===== */
        table {
            width: 100%;
            border-collapse: collapse;
            background-color: white;
            margin-bottom: 30px;
        }

        th {
            background-color: #1f2937;
            color: white;
            padding: 10px;
        }

        td {
            padding: 8px;
            text-align: center;
        }

        table, th, td {
            border: 1px solid #ccc;
        }

        /* ===== STATUS COLORS ===== */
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
            color: #2563eb; /* blue */
            font-weight: bold;
        }

        .status-closed {
            color: #dc2626; /* red */
            font-weight: bold;
        }

        /* ===== BUTTON ===== */
        input[type="submit"] {
            padding: 6px 14px;
            cursor: pointer;
            border: none;
            background-color: #2563eb;
            color: white;
            font-weight: bold;
            border-radius: 4px;
        }

        input[type="submit"]:hover {
            background-color: #1d4ed8;
        }

        /* ===== BACK BUTTON ===== */
        .back-btn {
            display: flex;
            justify-content: center;
            margin-top: 20px;
        }

        .back-btn a {
            text-decoration: none;
            background-color: #374151;
            color: white;
            padding: 10px 22px;
            border-radius: 6px;
            font-weight: bold;
        }

        .back-btn a:hover {
            background-color: #1f2937;
        }

        /* ===== FOOTER ===== */
        footer {
            height: var(--footer-height);
            position: fixed;
            bottom: 0;
            left: 0;
            width: 100%;
            background-color: #111827;
            color: #d1d5db;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
        }
    </style>
</head>

<body>

<!-- ===== HEADER ===== -->
<header>
    <div>Engineer Panel</div>
    <div>
        Engineer: <b><%= session.getAttribute("engineer") %></b>
    </div>
</header>

<!-- ===== CONTENT ===== -->
<div class="content">
    <div class="glass-box">

        <h2>Engineer Dashboard</h2>

        <table>
            <tr>
                <th>Ticket ID</th>
                <th>Issue</th>
                <th>Status</th>
                <th>Action</th>
            </tr>

            <%
                List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");

                if (tickets != null && !tickets.isEmpty()) {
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
                <td class="<%= statusClass %>"><%= t.getStatus() %></td>
                <td>
                    <% if (!"RESOLVED".equalsIgnoreCase(t.getStatus())
                            && !"CLOSED".equalsIgnoreCase(t.getStatus())) { %>

                    <form action="<%= request.getContextPath() %>/resolveTicket" method="post">
                        <input type="hidden" name="ticketId" value="<%= t.getTicketId() %>">
                        <input type="submit" value="Resolve">
                    </form>

                    <% } else { %>
                        ✔ Completed
                    <% } %>
                </td>
            </tr>

            <% } } else { %>
            <tr>
                <td colspan="4" style="text-align:center;">⚠ No tickets assigned</td>
            </tr>
            <% } %>
        </table>

        <!-- ===== BACK TO LOGIN (BOTTOM) ===== -->
        <div class="back-btn">
            <a href="<%= request.getContextPath() %>/login.jsp">⬅ Back to Login</a>
        </div>

    </div>
</div>

<!-- ===== FOOTER ===== -->
<footer>
    © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
</footer>

</body>
</html>
