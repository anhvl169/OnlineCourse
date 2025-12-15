/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.user;

import controller.BaseRequiredAuthenticationController;
import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

/**
 *
 * @author vulea
 */
public class DeactiveAccount extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        if (!account.getRole().getRoleName().equals("Admin")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }

        String raw_id = req.getParameter("id");
        int userId = 0;
        if (raw_id != null) {
            userId = Integer.parseInt(raw_id);
        }
        if (account.getUserId() == userId) {
            resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=accounts&message=2");
            return;
        }
        UserDAO udb = new UserDAO();
        udb.deactivateUser(userId);
        resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=accounts");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {

    }

}
