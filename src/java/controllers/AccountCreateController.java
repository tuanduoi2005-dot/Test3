/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dal.AccountDAO;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Account;
import models.Role;

/**
 *
 * @author longb
 */
public class AccountCreateController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("views/AccountCreate.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accountId = request.getParameter("accountId");
        String password = request.getParameter("password");
        int roleId = Integer.parseInt(request.getParameter("roleId"));
//        Account account = new Account(accountId, password, roleId);
        //  Tạo Role từ roleId
        Role role = new Role(roleId, null); // roleName không cần thiết khi insert
        Account account = new Account(accountId, password, role);
        AccountDAO dao = new AccountDAO();
        dao.CreateAccount(account);
        response.sendRedirect("Accounts");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
