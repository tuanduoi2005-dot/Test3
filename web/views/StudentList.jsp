<%-- 
    Document   : StudentList
    Created on : Oct 1, 2025, 10:37:55 PM
    Author     : longb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="models.StudentList" %>
<%@page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student Management</title>
    </head>
    <body>
        <h2>Students</h2>
        <div>
            <a href="StudentCreate">Create New Student</a> <br>
            <table>
                <tr>List of students</tr>
                <tr>
                    <th>Roll Number</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Birthday</th>
                    <th>Gender</th>
                    <th>Specialization</th>
                    <th>English1</th>
                    <th>English2</th>
                    <th>English3</th>
                    <th>English4</th>
                </tr>
                <% List<StudentList> studentlist = (ArrayList<StudentList>)request.getAttribute("studentlist"); %>
                <% for(StudentList st : studentlist) { %>
                <tr>
                    <td><%= st.rollNumber %></td>
                    <td><%= st.firstName %></td>
                    <td><%= st.lastName %></td>
                    <td><%= st.birthday %></td>
                    <td><%= st.gender %></td>
                    <td><%= st.specialization %></td>
                    <td><%= st.english1 %></td>
                    <td><%= st.english2 %></td>
                    <td><%= st.english3 %></td>
                    <td><%= st.english4 %></td>
                </tr>
                <% } %>
            </table>
        </div>
    </body>
</html>
