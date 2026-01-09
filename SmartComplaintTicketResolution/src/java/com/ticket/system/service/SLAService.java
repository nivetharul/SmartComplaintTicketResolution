package com.ticket.system.service;

import com.ticket.system.dao.TicketDAO;
import com.ticket.system.model.Ticket;

import java.util.List;

public class SLAService {

    public void checkAndEscalateTickets() {

        System.out.println("⏱ SLA Check Started...");

        try {
            TicketDAO dao = new TicketDAO();

            // Get tickets where SLA is breached
            List<Ticket> breachedTickets = dao.getSLABreachedTickets();

            if (breachedTickets == null || breachedTickets.isEmpty()) {
                System.out.println("✅ No SLA breached tickets found.");
                return;
            }

            System.out.println("🚨 Breached tickets count: " + breachedTickets.size());

            // Escalate each breached ticket
            for (Ticket t : breachedTickets) {
                dao.escalateTicket(t.getTicketId());
                System.out.println("⬆ Escalated Ticket ID: " + t.getTicketId());
            }

            System.out.println("✅ SLA Check Completed Successfully.");

        } catch (Exception e) {
            System.out.println("❌ SLA JOB ERROR");
            e.printStackTrace();
        }
    }
}
