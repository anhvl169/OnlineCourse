/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Date;
import java.util.List;
import model.Category;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class CourseEdit extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {

        if (account.getRole().getRoleName().equals("Student")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }

        String raw_courseId = req.getParameter("courseId");
        if (raw_courseId == null) {
            return;
        }
        int courseId = Integer.parseInt(raw_courseId);
        CourseDAO cdb = new CourseDAO();
        List<Category> catelist = cdb.getAllCate();
        Course c = cdb.getCourseByID(courseId);
        req.setAttribute("course", c);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("./views/Course/edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        if (account.getRole().getRoleName().equals("Student")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }
        try {
            int courseId = Integer.parseInt(req.getParameter("courseId"));
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            double price = Double.parseDouble(req.getParameter("price"));
            String imageUrl = req.getParameter("imageUrl");
            int categoryId = Integer.parseInt(req.getParameter("categoryId"));
            boolean status = "on".equals(req.getParameter("status"));

            Course c = new Course();
            c.setCourseId(courseId);
            c.setTitle(title);
            c.setDescription(description);
            c.setPrice(price);
            c.setImageUrl(imageUrl);
            c.setCategoryId(categoryId);
            c.setStatus(status);

            CourseDAO cdb = new CourseDAO();
            cdb.updateCourse(c);

            resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=courses");

        } catch (Exception e) {
            req.setAttribute("message", "Cập nhật khóa học thất bại");
            doGet(req, resp);
        }

    }

}
