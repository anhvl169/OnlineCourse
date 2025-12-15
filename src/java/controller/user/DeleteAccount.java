/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.user;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dal.UserDAO;
import java.util.ArrayList;
import java.util.List;
import model.Course;
import model.User;

/**
 *
 * @author vulea
 */
public class DeleteAccount extends BaseRequiredAuthenticationController {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        if (!account.getRole().getRoleName().equals("Admin")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }
        String raw_userId = req.getParameter("id");
        int userId = 0;
        if (raw_userId == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        userId = Integer.parseInt(raw_userId);
        UserDAO udb = new UserDAO();
        CourseDAO cdao = new CourseDAO();
        List<Course> encourse = cdao.getCoursesByAccountId(userId);
        if (encourse != null) {
            resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=accounts&message=1&id=" + userId);
            return;
        }
        udb.deleteAcc(userId);
        resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=accounts");

    }

}
