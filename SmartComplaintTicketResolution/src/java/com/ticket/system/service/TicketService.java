package com.ticket.system.service;

import com.ticket.system.dao.TicketDAO;

public class TicketService {

    private TicketDAO ticketDAO = new TicketDAO();

    // 🎯 Priority logic
    public String getPriority(String category) {
        if (category == null) return "LOW";

        if (category.equalsIgnoreCase("Server"))
            return "HIGH";
        else if (category.equalsIgnoreCase("Network"))
            return "MEDIUM";
        else
            return "LOW";
    }

    // ⏱️ SLA logic
    public int getSLA(String priority) {
        if (priority == null) return 24;

        if (priority.equalsIgnoreCase("HIGH"))
            return 4;
        else if (priority.equalsIgnoreCase("MEDIUM"))
            return 8;
        else
            return 24;
    }

    // 🔒 ADMIN – CLOSE TICKET (FINAL & SAFE)
    public boolean closeTicketByAdmin(int ticketId) {

        try {
            boolean result = ticketDAO.closeTicket(ticketId);

            // 🔍 Debug log (VERY IMPORTANT)
            System.out.println(
                "TicketService.closeTicketByAdmin → ticketId="
                + ticketId + ", result=" + result
            );

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
