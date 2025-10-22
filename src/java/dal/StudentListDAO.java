///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package dal;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import models.StudentList;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import models.Specializations;
//
///**
// *
// * @author longb
// */
//public class StudentListDAO extends DBContext {
//
//    PreparedStatement stm;
//    ResultSet rs;
////    private static List<StudentList> stlist = new ArrayList<StudentList>(
////            Arrays.asList(
////                    new StudentList("HE190001", "Nam", "Nguyen Thanh", "2004-01-01", "Male", "Software Engineering", "Passed", "Passed", "Passed", "Passed"),
////                    new StudentList("HE190002", "Thuy", "Nguyen Thi", "2004-10-01", "FeMale", "Software Engineering", "Passed", "Passed", "Passed", "Not Passed"),
////                    new StudentList("HE190003", "Huong", "Tran Thi", "2004-01-12", "FeMale", "Artificial Intelligence", "Passed", "Passed", "Passed", "Passed")
////            )
////    );
//
//    public List<StudentList> getStudent() {
//        List<StudentList> stlist = new ArrayList<>();
//        try {
//            String sql = """
//            SELECT s.rollNumber,
//                   s.firstName,
//                   s.lastName,
//                   s.birthday,
//                   s.gender,
//                   sp.specId,
//                   sp.specName,
//                   s.english1,
//                   s.english2,
//                   s.english3,
//                   s.english4
//            FROM Students s
//            INNER JOIN Specializations sp ON s.specId = sp.specId
//        """;
//
//            stm = connection.prepareStatement(sql);
//            rs = stm.executeQuery();
//
//            while (rs.next()) {
//                String rollNum = rs.getString("rollNumber");
//                String fname = rs.getString("firstName");
//                String lname = rs.getString("lastName");
//                String birth = rs.getString("birthday");
//                String gender = rs.getString("gender");
////                String major = rs.getString("specName"); // <-- lấy specName thay vì specId
//                String specId = rs.getString("specId");
//                String specName = rs.getString("specName");
//                Specializations major = new Specializations(specId, specName);
//                String english1 = rs.getString("english1");
//                String english2 = rs.getString("english2");
//                String english3 = rs.getString("english3");
//                String english4 = rs.getString("english4");
//
//                stlist.add(new StudentList(rollNum, fname, lname, birth, gender, major, english1, english2, english3, english4));
//            }
//
//        } catch (Exception ex) {
//            System.out.println("getStudents: " + ex.getMessage());
//        }
//        return stlist;
//    }
//
//    public StudentList CreateStudent(StudentList sl) {
//
//        try {
//            String SQL = """
//                         insert into Students(rollNumber, firstName, lastName, birthday, gender, specId, english1, english2, english3, english4)
//                         values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
//                         """;
//            stm = connection.prepareCall(SQL);
//            stm.setString(1, sl.rollNumber);
//            stm.setString(2, sl.firstName);
//            stm.setString(3, sl.lastName);
//            stm.setString(4, sl.birthday);
//            stm.setString(5, sl.gender);
//            stm.setInt(6, Integer.parseInt(sl.specialization));
//            stm.setString(7, sl.english1);
//            stm.setString(8, sl.english2);
//            stm.setString(9, sl.english3);
//            stm.setString(10, sl.english4);
//            stm.execute();
//        } catch (Exception ex) {
//            System.out.println("CreateStudent: " + ex.getMessage());
//        }
//        return sl;
//    }
//
//}
