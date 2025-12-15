/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.CourseDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Category;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class Profile extends BaseRequiredAuthenticationController {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        CourseDAO cdao = new CourseDAO();
        List<Course> enrolledCourses = cdao.getCoursesByAccountId(account.getUserId());
        List<Category> catelist = cdao.getAllCate();
        req.setAttribute("enrolledCourses", enrolledCourses);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("./views/Account/profile.jsp").forward(req, resp);
    }

}
