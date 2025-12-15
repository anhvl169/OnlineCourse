/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

/**
 *
 * @author vulea
 */
public class CourseDelete extends BaseRequiredAuthenticationController {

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
        cdb.deleteCourse(courseId);
        resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=courses");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {

    }

}
