package com.ticket.system.dao;

import com.ticket.system.model.Ticket;
import com.ticket.system.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    /* ===============================
       1️⃣ CREATE TICKET
       =============================== */
    public boolean createTicket(Ticket ticket) {

        String sql = "INSERT INTO tickets " +
                "(user_id, category, issue, priority, status, sla_hours, created_time) " +
                "VALUES (?, ?, ?, ?, 'OPEN', ?, NOW())";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticket.getUserId());
            ps.setString(2, ticket.getCategory());
            ps.setString(3, ticket.getIssue());
            ps.setString(4, ticket.getPriority());
            ps.setInt(5, ticket.getSlaHours());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("❌ Error in createTicket()");
            e.printStackTrace();
        }
        return false;
    }

    /* ===============================
       2️⃣ ASSIGN ENGINEER
       =============================== */
    public boolean assignEngineer(int ticketId, String engineerName) {

        String sql = "UPDATE tickets " +
                "SET engineer_name=?, status='IN_PROGRESS' " +
                "WHERE ticket_id=? AND status <> 'CLOSED'";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, engineerName);
            ps.setInt(2, ticketId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("❌ Error in assignEngineer()");
            e.printStackTrace();
        }
        return false;
    }

    /* ===============================
       3️⃣ RESOLVE TICKET
       =============================== */
    public boolean resolveTicket(int ticketId, String engineer) {

        String sql = "UPDATE tickets SET status='RESOLVED' " +
                "WHERE ticket_id=? AND LOWER(engineer_name)=LOWER(?) " +
                "AND status='IN_PROGRESS'";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            ps.setString(2, engineer);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("❌ Error in resolveTicket()");
            e.printStackTrace();
        }
        return false;
    }

    /* ===============================
       4️⃣ ENGINEER DASHBOARD
       =============================== */
    public List<Ticket> getTicketsByEngineer(String engineerName) {

        List<Ticket> list = new ArrayList<>();

        String sql = "SELECT * FROM tickets " +
                "WHERE LOWER(engineer_name)=LOWER(?) AND status <> 'CLOSED'";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, engineerName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ticket t = new Ticket();
                    t.setTicketId(rs.getInt("ticket_id"));
                    t.setIssue(rs.getString("issue"));
                    t.setCategory(rs.getString("category"));
                    t.setPriority(rs.getString("priority"));
                    t.setStatus(rs.getString("status"));
                    t.setEngineerName(rs.getString("engineer_name"));
                    list.add(t);
                }
            }

        } catch (Exception e) {
            System.err.println("❌ Error in getTicketsByEngineer()");
            e.printStackTrace();
        }
        return list;
    }

    /* ===============================
       5️⃣ USER HISTORY
       =============================== */
    public List<Ticket> getTicketsByUserId(int userId) {

        List<Ticket> list = new ArrayList<>();

        String sql = "SELECT * FROM tickets WHERE user_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ticket t = new Ticket();
                    t.setTicketId(rs.getInt("ticket_id"));
                    t.setIssue(rs.getString("issue"));
                    t.setCategory(rs.getString("category"));
                    t.setStatus(rs.getString("status"));
                    list.add(t);
                }
            }

        } catch (Exception e) {
            System.err.println("❌ Error in getTicketsByUserId()");
            e.printStackTrace();
        }
        return list;
    }

    /* ===============================
       6️⃣ SLA BREACH
       =============================== */
    public List<Ticket> getSLABreachedTickets() {

        List<Ticket> list = new ArrayList<>();

        String sql = "SELECT * FROM tickets " +
                "WHERE status NOT IN ('CLOSED','RESOLVED') " +
                "AND TIMESTAMPDIFF(HOUR, created_time, NOW()) > sla_hours";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ticket t = new Ticket();
                t.setTicketId(rs.getInt("ticket_id"));
                t.setIssue(rs.getString("issue"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }

        } catch (Exception e) {
            System.err.println("❌ Error in getSLABreachedTickets()");
            e.printStackTrace();
        }
        return list;
    }

    /* ===============================
       7️⃣ ESCALATE
       =============================== */
    public boolean escalateTicket(int ticketId) {

        String sql = "UPDATE tickets SET status='ESCALATED' " +
                "WHERE ticket_id=? AND status NOT IN ('CLOSED','ESCALATED')";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("❌ Error in escalateTicket()");
            e.printStackTrace();
        }
        return false;
    }

    /* ===============================
       8️⃣ ADMIN – ALL TICKETS
       =============================== */
    public List<Ticket> getAllTickets() {

        List<Ticket> list = new ArrayList<>();

        String sql = "SELECT * FROM tickets ORDER BY created_time DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ticket t = new Ticket();
                t.setTicketId(rs.getInt("ticket_id"));
                t.setIssue(rs.getString("issue"));
                t.setCategory(rs.getString("category"));
                t.setPriority(rs.getString("priority"));
                t.setStatus(rs.getString("status"));
                t.setEngineerName(rs.getString("engineer_name"));
                t.setSlaHours(rs.getInt("sla_hours"));
                list.add(t);
            }

        } catch (Exception e) {
            System.err.println("❌ Error in getAllTickets()");
            e.printStackTrace();
        }
        return list;
    }

    /* ===============================
       9️⃣ ADMIN – CLOSE TICKET
       =============================== */
    public boolean closeTicket(int ticketId) {

    String sql = "UPDATE tickets " +
            "SET status='CLOSED', closed_at=NOW() " +
            "WHERE ticket_id=? " +
            "AND TRIM(UPPER(status)) IN ('RESOLVED','ESCALATED')";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, ticketId);

        int rows = ps.executeUpdate();
        System.out.println("Rows updated = " + rows);

        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
        /* ===============================
       9️⃣ ADMIN – DELETE TICKET
       =============================== */
    
    public void deleteTicket(int ticketId) throws Exception {

    Connection con = DBUtil.getConnection();
    PreparedStatement ps =
        con.prepareStatement("DELETE FROM tickets WHERE ticket_id=?");

    ps.setInt(1, ticketId);
    ps.executeUpdate();

    con.close();
}



}
