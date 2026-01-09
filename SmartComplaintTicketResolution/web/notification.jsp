<%-- 
    Document   : notification
    Created on : 29 Dec 2025, 4:10:03 pm
    Author     : DHILIP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ page import="com.ticket.system.util.EmailUtil" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        <%
    try {
        EmailUtil.sendEmail("example_engineer@gmail.com", 
                            "Test Email", 
                            "This is a test notification from Smart Ticket System.");
        out.println("Email sent successfully!");
    } catch (Exception e) {
        out.println("Error sending email: " + e.getMessage());
    }
%>
    </body>
</html>
