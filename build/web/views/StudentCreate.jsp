<%-- 
    Document   : StudentCreate
    Created on : Oct 12, 2025, 4:50:47 PM
    Author     : longb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>StudentCreate</title>
    </head>
    <body>
        <h2>Create New Student</h2>
        <form action="StudentCreate" method="POST">
            <table>

                <tr>
                    <td>Roll Number</td>
                    <td><input type="text" name="rollNumber"></td>
                </tr>
                <tr>
                    <td>First Name</td>
                    <td><input type="text" name="firstName"></td>
                </tr>
                <tr>
                    <td>Last Name</td>
                    <td><input type="text" name="lastName"></td>
                </tr>
                <tr>
                    <td>Birthday</td>
                    <td><input type="date" name="birthday"></td>
                </tr>
                <tr>    
                    <td>Gender</td>
                    <td>
                        <input type="radio" name="gender" value="M">Male
                        <input type="radio" name="gender" value="F">FeMale
                    </td>
                </tr>
                <tr>
                    <td>Specialization</td>
                    <td>
                        <select name="specId">
                            <option value="1" >Software Engineering</option>
                            <option value="2" >Information Assurance</option>
                            <option value="3" >Artificial Intelligence</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td>English: </td>
                    <td>
                        <input type="checkbox" name="english1" value="English1"> English 1 <br>
                        <input type="checkbox" name="english2" value="English2"> English 2 <br>
                        <input type="checkbox" name="english3" value="English3"> English 3 <br>
                        <input type="checkbox" name="english4" value="English4"> English 4
                    </td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="Create"></td>
                </tr>
                <tr>
                    <td></td>
                    <td><a href="StudentManagement">Cancel</a></td>
                </tr>

            </table>
        </form>
    </body>
</html>
