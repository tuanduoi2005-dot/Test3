<%-- 
    Document   : index
    Created on : Sep 23, 2025, 11:29:58 AM
    Author     : longb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link rel="stylesheet" href="/demo/static/css/styles.css" />
    </head>
    <body>
        <div>
            <%
                String username = request.getParameter("username");
                String password = request.getParameter("password");
                if(username == null) username = "";
                if(password == null) password = "";
            %>
            <h4>Login Page - JSP</h4>
            <div>
                <form action="Login" method="POST">
                    <label>Username:</label>
                    <input type="text" name="username" value="<%= username %>" />
                    <br>
                    <label>Password:</label>
                    <input type="password" name="password" value="<%= password %>" />
                    <br>
                    <button type="submit">Login</button>
                </form>

                <%
                    String error = (String)request.getAttribute("error");
    if (error == null) error = "";
                %>

                <div><%= error %></div>
            </div>
        </div>
    </body>
</html>

