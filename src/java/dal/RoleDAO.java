/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.Role;

/**
 *
 * @author vulea
 */
public class RoleDAO extends DBContext {

    public ArrayList<Role> getByAccount(int AccountID) {
        ArrayList<Role> roles = new ArrayList<>();
        try {
            String sql = "SELECT r.role_id,r.role_name\n"
                    + "FROM Users us\n"
                    + "LEFT JOIN Roles r ON r.role_id = us.role_id\n"
                    + "WHere us.user_id = ?";
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, AccountID);
            ResultSet rs = stm.executeQuery();

            Role temp = new Role();
            temp.setRoleId(-1);

            while (rs.next()) {
                int rid = rs.getInt("role_id");
                if (rid != temp.getRoleId()) {
                    temp = new Role();
                    temp.setRoleId(rid);
                    temp.setRoleName(rs.getString("role_name"));
                    roles.add(temp);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(RoleDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(RoleDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return roles;
    }

    public ArrayList<Role> getAllRole() {
        ArrayList<Role> roles = new ArrayList<>();
        try {
            String sql = "SELECT r.role_id,r.role_name\n"
                    + "FROM Roles r\n";
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Role r = new Role();
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                roles.add(r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(RoleDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(RoleDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return roles;
    }
}
