/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import dal.UserDAO;
import java.io.IOException;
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
public class CreateCourse extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        if (account.getRole().getRoleName().equals("Student")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }
        CourseDAO cdb = new CourseDAO();
        UserDAO udb = new UserDAO();
        List<User> allAuthor = udb.getAllAuthor();
        List<Category> catelist = cdb.getAllCate();
        req.setAttribute("allAuthor", allAuthor);
        req.setAttribute("catelist", catelist);
        req.getRequestDispatcher("./views/Course/create.jsp").forward(req, resp);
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
            String title = req.getParameter("title");
            int authorId = Integer.parseInt(req.getParameter("authorId"));
            String description = req.getParameter("description");
            double price = Double.parseDouble(req.getParameter("price"));
            String imageUrl = req.getParameter("imageUrl");
            int categoryId = Integer.parseInt(req.getParameter("categoryId"));
            boolean status = "on".equals(req.getParameter("status"));

            Course c = new Course();
            c.setTitle(title);
            c.setDescription(description);
            c.setPrice(price);
            c.setImageUrl(imageUrl);
            c.setCategoryId(categoryId);
            c.setAuthorId(authorId);
            c.setStatus(status);

            CourseDAO cdb = new CourseDAO();
            cdb.addCourse(c);
            req.setAttribute("course", c);
            resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=courses");

        } catch (Exception e) {

            req.setAttribute("message", "Cập nhật khóa học thất bại");
            doGet(req, resp);
        }

    }

}
