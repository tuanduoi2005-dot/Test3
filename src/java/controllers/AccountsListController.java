/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dal.AccountDAO;
import dal.RoleDAO;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
//import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.Account;
import models.Role;

/**
 *
 * @author longb
 */
public class AccountsListController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login");
        } else {
            //xuong dal de lay toan bo danh sach Accounts
            AccountDAO dao = new AccountDAO();
            List<Account> accounts = dao.getAccounts();
            RoleDAO rdao = new RoleDAO();
            List<Role> roles = rdao.GetRoles();
            roles.add(new Role(0, "ALL"));

            //tra lai danh sasch cho view hien thi
            RequestDispatcher rd = request.getRequestDispatcher("/views/AccountList.jsp");
            request.setAttribute("accounts", accounts);
            request.setAttribute("roles", roles);
            rd.forward(request, response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchValue = request.getParameter("search");
        int roleId = Integer.parseInt(request.getParameter("roleId"));

        AccountDAO dao = new AccountDAO();
        List<Account> accounts = dao.SeachAccountById(searchValue, roleId);
        RoleDAO rdao = new RoleDAO();
        List<Role> roles = rdao.GetRoles();
        roles.add(new Role(0, "ALL"));

//        if (searchValue == null || searchValue.trim().isEmpty()) {
//            accounts = dao.getAccounts();
//        } else {
//            accounts = dao.SeachAccountById(searchValue.trim());
//        }
        RequestDispatcher rd = request.getRequestDispatcher("/views/AccountList.jsp");
//                request.setAttribute("search", searchValue);
        request.setAttribute("accounts", accounts);
        request.setAttribute("roles", roles);
        rd.forward(request, response);

    }

}
