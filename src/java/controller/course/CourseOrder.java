/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import dal.UserDAO;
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
public class CourseOrder extends BaseRequiredAuthenticationController {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("courseId"));
        String state = req.getParameter("state");
        CourseDAO dao = new CourseDAO();
        UserDAO udao = new UserDAO();
        List<User> userlist = udao.getAllUser();
        List<Category> catelist = dao.getAllCate();
        Course c = dao.getCourseByID(id);
        req.setAttribute("state", state);
        req.setAttribute("course", c);
        req.setAttribute("authour", userlist);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("./views/Course/order.jsp").forward(req, resp);
    }

}
