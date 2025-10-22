/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import models.Account;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import models.Role;

/**
 *
 * @author longb
 */
public class AccountDAO extends DBContext {

    PreparedStatement stm; //moi cau lenh cua sql
    ResultSet rs; //huong ve ket qua cua sql

//    private static List<Account> accounts = new ArrayList<Account>(
//            Arrays.asList(
//                    new Account("AD0001", "12", 1),
//                    new Account("HE0002", "65", 2)
//            )
//    );
    public Account GetAccountById(String id) {

        Account account = null;
        try {
//            String strSQL = "select * from Accounts where accountId = ?";//truyen dau ? de nguoi dung tu dong truyen du lieu vao
            String strSQL = """
                        SELECT a.accountId, a.password, r.roleID, r.roleName
                        FROM Accounts a
                        JOIN Roles r ON a.roleID = r.roleID
                        WHERE a.accountId = ?
                    """;
            stm = connection.prepareCall(strSQL);
            stm.setString(1, id);
            rs = stm.executeQuery();
            while (rs.next()) {
                String accountId = rs.getString("accountId");
                String password = rs.getString("password");
                int roleId = rs.getInt("roleID");
//                account = new Account(accountId, password, roleId);
                String roleName = rs.getString("roleName");
                Role role = new Role(roleId, roleName);
                account = new Account(accountId, password, role);

            }
        } catch (Exception ex) {
            System.out.println("GetAccountById" + ex.getMessage());
        }
        return account;

        //stm: neu kieu DL la int thi set int...
        //rs: hung ket qua tra ve 
        // get - set: tuy theo gia tri (int ...)
    }

    //tra lai toan bo danh sach
    public List<Account> getAccounts() {
        List<Account> accounts = new ArrayList<Account>();
        try {
//            String strSQL = " select * from Accounts";
            String strSQL = """
                select a.accountId, a.password, r.roleID, r.roleName
                from Accounts a 
                join Roles r
                on a.roleId = r.roleId
                """;
            stm = connection.prepareCall(strSQL);
            rs = stm.executeQuery();
            while (rs.next()) {
                String accountId = rs.getString("accountId");
                String password = rs.getString("password");
                int roleId = rs.getInt("roleID");
                String roleName = rs.getString("roleName");
                Role role = new Role(roleId, roleName);
                Account account = new Account(accountId, password, role);
                accounts.add(account);
//                accounts.add(new Account(accountId, password, roleId));
            }
        } catch (Exception ex) {
            System.out.print("GetAccounts:" + ex.getMessage());
        }
        return accounts;
    }

    public Account CreateAccount(Account account) {
        Account found = GetAccountById(account.username);
        if (found != null) {
            return null;
        }

        try {
            String strSQL = "insert into Accounts(accountId, password, roleID)"
                    + "values(?, ?, ?)";
            stm = connection.prepareCall(strSQL);
            stm.setString(1, account.username);
            stm.setString(2, account.password);
//            stm.setInt(3, account.roleId);
            stm.setInt(3, account.getRole().getRoleId());

            stm.execute();
        } catch (Exception ex) {
            System.out.println("CreateAccount: " + ex.getMessage());
        }
        return account;
    }

    public Account EditAccount(Account account) {
        try {
            String sql = """
                          UPDATE Accounts SET password = ?, roleId = ? WHERE accountId = ?
                         """;

            stm = connection.prepareCall(sql);
            stm.setString(1, account.password);
//            stm.setInt(2, account.roleId);
            stm.setInt(2, account.getRole().getRoleId());

            stm.setString(3, account.username);
            stm.execute();
        } catch (Exception ex) {
            System.out.println("EditAccount: " + ex.getMessage());
        }
        return account;
    }

    public Account DeleteAccount(String id) {
        Account found = GetAccountById(id);
        if (found == null) {
            return null;
        }
        try {
            String strSQL = """
                            delete from Accounts where accountId = ?
                            """;
            stm = connection.prepareCall(strSQL);
            stm.setString(1, id);
            stm.execute();
        } catch (Exception ex) {
            System.out.println("DeleteAccount:  + ex.getMessage()");
        }
        return found;
    }

    public List<Account> SeachAccountById(String id, int rId) {
        List<Account> list = new ArrayList<Account>();
        try {
            String sql = """
            SELECT a.accountId, a.password, r.roleID, r.roleName
            FROM Accounts a
            JOIN Roles r ON a.roleID = r.roleID
            WHERE a.accountId LIKE ?
            """;
            if(rId > 0) sql += "and a.roleId = ?";
            stm = connection.prepareStatement(sql);
            stm.setString(1, "%" + id + "%"); // thêm % để tìm gần đúng
            if(rId > 0) stm.setInt(2, rId);
            rs = stm.executeQuery();

            while (rs.next()) {
                String accountId = rs.getString("accountId");
                String password = rs.getString("password");
                int roleId = rs.getInt("roleID");
                String roleName = rs.getString("roleName");
                Role role = new Role(roleId, roleName);
                Account account = new Account(accountId, password, role);
                list.add(account);
//                accounts.add(new Account(accountId, password, roleId));
            }
        } catch (Exception ex) {
            System.out.println("SeachAccountById:  + ex.getMessage()");
        }
        return list;
    }

}
