package com.sms.dao;
import java.sql.*;
import com.sms.model.Principal;
import com.sms.util.DBUtil;

public class PrincipalDAO {

    public Principal getPrincipalByUsername(String username) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM principal WHERE username=?");
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Principal(rs.getInt("id"), rs.getString("username"), rs.getString("password"));
        }
        return null;
    }
    
    public Principal validatePrincipal(String username, String password) {
        Principal p = null;
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM Principal WHERE username=? AND password=?"
            );
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Principal(rs.getInt("id"), rs.getString("username"), rs.getString("password"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }
}
