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
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Account;

/**
 *
 * @author longb
 */
@WebServlet(name="AccountDetailsController", urlPatterns={"/AccountDetails"})
public class AccountDetailsController extends HttpServlet {
   
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String id = request.getParameter("id");
        AccountDAO dao = new AccountDAO();
        Account account = dao.GetAccountById(id);
        
        RequestDispatcher rd = request.getRequestDispatcher("views/AccountDetails.jsp");
        request.setAttribute("account", account);
        rd.forward(request, response);

    } 


}
