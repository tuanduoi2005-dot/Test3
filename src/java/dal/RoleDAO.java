/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Role;

/**
 *
 * @author longb
 */
public class RoleDAO extends DBContext {

    PreparedStatement stm;
    ResultSet rs;

    public List<Role> GetRoles() {
        List<Role> roles = new ArrayList<Role>();
        try {
            String strSQL = "select * from Roles";
            stm = connection.prepareCall(strSQL);
            rs = stm.executeQuery();
            while (rs.next()) {
                int roleId = rs.getInt("roleId");
                String roleName = rs.getString("roleName");
                Role role = new Role(roleId, roleName);
                roles.add(role);
            }
        } catch (Exception ex) {
            System.out.println("GetRoles: " + ex.getMessage());
        }
        return roles;
    }

}
