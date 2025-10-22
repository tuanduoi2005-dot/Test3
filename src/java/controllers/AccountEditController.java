/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dal.AccountDAO;
import dal.RoleDAO;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import models.Account;
import models.Role;

/**
 *
 * @author longb
 */
public class AccountEditController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        AccountDAO dao = new AccountDAO();
        Account account = dao.GetAccountById(id);

        RoleDAO rdao = new RoleDAO();
        List<Role> roles = rdao.GetRoles();

        RequestDispatcher rd = request.getRequestDispatcher("views/AccountEdit.jsp");
        request.setAttribute("account", account);
        request.setAttribute("roles", roles);
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountId = request.getParameter("accountId");
        String password = request.getParameter("password");
        int roleId = Integer.parseInt(request.getParameter("roleId"));
//        Account account = new Account(accountId, password, roleId);
//  Tạo Role mới dựa trên roleId được chọn
        Role role = new Role(roleId, null);
        Account account = new Account(accountId, password, role);

        AccountDAO dao = new AccountDAO();
        dao.EditAccount(account);
        response.sendRedirect("Accounts");

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
