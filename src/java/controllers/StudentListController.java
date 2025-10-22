///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
// */
//
//package controllers;
//
//import dal.StudentListDAO;
//import jakarta.servlet.RequestDispatcher;
//import java.io.IOException;
//import java.io.PrintWriter;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.util.List;
//import models.StudentList;
//
///**
// *
// * @author longb
// */
//public class StudentListController extends HttpServlet {
//   
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//    throws ServletException, IOException {
//
//        StudentListDAO stdao = new StudentListDAO();
//        List<StudentList> studentlist = stdao.getStudent();
//        
//        RequestDispatcher rd = request.getRequestDispatcher("/views/StudentList.jsp");
//        request.setAttribute("studentlist", studentlist);
//        rd.forward(request, response);
//
//    } 
//
//
//}
