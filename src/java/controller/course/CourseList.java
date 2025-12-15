/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import dal.CourseDAO;
import dal.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class CourseList extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String cname = req.getParameter("cname");
        String raw_cateId = req.getParameter("cateId");
        int cateId = 0;
        if (raw_cateId != null) {
            cateId = Integer.parseInt(raw_cateId);
        }
        CourseDAO cdb = new CourseDAO();
        UserDAO udao = new UserDAO();
        List<User> userlist = udao.getAllUser();
        List<Category> catelist = cdb.getAllCate();
        List<Course> courselist = cdb.getAllCourses(cname, cateId);
        catelist.add(0, new Category(0, "All"));
        req.setAttribute("cname", cname);
        req.setAttribute("cateId", raw_cateId);
        req.setAttribute("courselist", courselist);
        req.setAttribute("authour", userlist);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("./views/Course/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    }

}
