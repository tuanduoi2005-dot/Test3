<%-- 
    Document   : managerment
    Created on : Sep 23, 2025, 11:09:35 AM
    Author     : longb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<html>
    <head>
        <title>Management</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>
        <% 
            String username = request.getParameter("username");
        %>
        <div>Account: <%=username%></div>
        <div>
            <h4>Management System - Java Server Page(JSP)</h4>

            <a href="Accounts">Accounts</a> <!--the a la lay phuong thuc get -->
            <br><a href="StudentManagement">Student Management</a>
        </div>
    </body>
</html>