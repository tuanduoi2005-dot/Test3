<%-- 
    Document   : AccountEdit
    Created on : Oct 9, 2025, 8:25:04 AM
    Author     : longb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="models.Account" %>
<%@page import="java.util.ArrayList" %>
<%@page import="models.Role" %>
<%@page import="java.util.List" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AccountEdit</title>
    </head>
    <body>
        <h2>Edit An Account</h2>
        <% Account acc = (Account)request.getAttribute("account"); %>
        <% if(acc != null) { %>
        <div>
            <form action="AccountEdit" method="POST">
                <table>
                    <tr>
                        <td>AccountId:</td>
                        <td><input type="text" name="accountId" value="<%= acc.username %>" readonly></td>
                    </tr>
                    <tr>
                        <td>Password</td>
                        <td><input type="password" name="password" value="<%= acc.password %>"></td>
                    </tr>
                    <tr>
                        <td>Role</td>
                        <td>
                            <% List<Role> roles = (ArrayList<Role>) request.getAttribute("roles"); %>
                            <select name="roleId">
                                <% for (Role role : roles) { %>
                                <option value="<%= role.RoleId %>"
                                        <%= (role.RoleId == acc.Role.RoleId) ? "selected" : "" %>>
                                    <%= role.RoleName %>
                                </option>
                                <% } %>
                            </select>
                        </td>
                    </tr>

                    <tr>
                        <td></td>
                        <td>
                            <button type="submit">Save</button>
                            <a href="Accounts">Cancel</a>
                        </td>

                    </tr>
                </table>
            </form>
        </div>
        <% } %>
        <a href="Accounts">Back to list</a>
    </body>
</html>