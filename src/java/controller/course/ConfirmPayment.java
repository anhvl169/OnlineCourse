/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.course;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import dal.OrderDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class ConfirmPayment extends BaseRequiredAuthenticationController {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {

        String rawCourseId = req.getParameter("courseId");

        if (rawCourseId == null) {
            resp.sendError(400, "Thiếu courseId");
            return;
        }

        int courseId;
        try {
            courseId = Integer.parseInt(rawCourseId);
        } catch (NumberFormatException e) {
            resp.sendError(400, "courseId không hợp lệ");
            return;
        }

        CourseDAO cdao = new CourseDAO();
        OrderDAO odao = new OrderDAO();
        Course course = cdao.getCourseByID(courseId);

        if (course == null) {
            resp.sendError(404, "Khóa học không tồn tại");
            return;
        }

        boolean exists = odao.isEnrolled(account.getUserId(), courseId);

        if (exists) {
            resp.sendRedirect(req.getContextPath() + "/CourseOrder?courseId=" + rawCourseId + "&state=exists");
            return;
        }

        odao.insertEnrollment(account.getUserId(), courseId, course.getPrice());

        req.setAttribute("course", course);
        req.setAttribute("price", course.getPrice());
        req.setAttribute("message", "Thanh toán thành công!");

        req.getRequestDispatcher("/views/Course/success.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/home");
    }

}
