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
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Category;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class CourseDetail extends HttpServlet {

    private User getAuthenticated(HttpServletRequest req) {
        HttpSession session = req.getSession();
        User account = (User) session.getAttribute("account");
        return account;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User account = getAuthenticated(req);

        int id = Integer.parseInt(req.getParameter("courseId"));

        CourseDAO dao = new CourseDAO();
        UserDAO udao = new UserDAO();

        List<User> userlist = udao.getAllUser();
        List<Category> catelist = dao.getAllCate();
        if (account != null) {
            List<Course> enrolledCourses = dao.getCoursesByAccountId(account.getUserId());
            req.setAttribute("enrolledCourses", enrolledCourses);
        }
        Course c = dao.getCourseByID(id);

        req.setAttribute("course", c);
        req.setAttribute("authour", userlist);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("/views/Course/detail.jsp").forward(req, resp);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    }

}
