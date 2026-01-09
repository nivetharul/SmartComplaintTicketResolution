package com.ticket.system.dao;

import com.ticket.system.model.User;
import com.ticket.system.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // ================= LOGIN VALIDATION =================
    public User validateUser(String username, String password) throws Exception {

        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
        );

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User u = new User();
            u.setUserId(rs.getInt("user_id"));
            u.setUsername(rs.getString("username"));
            u.setRole(rs.getString("role"));
            return u;
        }
        return null;
    }

    // ================= CHECK USER EXISTS =================
    public static boolean isUserExists(String username) {
        boolean exists = false;

        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT user_id FROM users WHERE username=?"
            );

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            exists = rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    // ================= SAVE NEW USER (SIGNUP) =================
    public static void saveUser(User user) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(username, password, role) VALUES (?, ?, ?)"
            );

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
