///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
// */
//package controllers;
//
//import dal.StudentListDAO;
//import jakarta.servlet.RequestDispatcher;
//import java.io.IOException;
//import java.io.PrintWriter;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import models.StudentList;
//
///**
// *
// * @author longb
// */
//@WebServlet(name = "StudentCreateController", urlPatterns = {"/StudentCreate"})
//public class StudentCreateController extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        RequestDispatcher rd = request.getRequestDispatcher("views/StudentCreate.jsp");
//        rd.forward(request, response);
//
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String rollNum = request.getParameter("rollNumber");
//        String fname = request.getParameter("firstName");
//        String lname = request.getParameter("lastName");
//        String birth = request.getParameter("birthday");
//        String gender = request.getParameter("gender");
//        String major = request.getParameter("specId");
//        String english1 = request.getParameter("english1");
//        String english2 = request.getParameter("english2");
//        String english3 = request.getParameter("english3");
//        String english4 = request.getParameter("english4");
//        if (english1 != null) {
//            english1 = "Passed";
//        } else {
//            english1 = "Not Passed";
//        }
//        english2 = english2 != null ? "Passed" : "Not Passed";
//        english3 = english3 != null ? "Passed" : "Not Passed";
//        english4 = english4 != null ? "Passed" : "Not Passed";
//        StudentList stl = new StudentList(rollNum, fname, lname, birth, gender, major, english1, english2, english3, english4);
//
//        StudentListDAO stDao = new StudentListDAO();
//        stDao.CreateStudent(stl);
//        response.sendRedirect("StudentManagement");
//
//    }
//
//}
