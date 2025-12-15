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
 * Account edit danh cho giao vien và hoc sinh
 * @author vulea
 */
public class AccountEdit extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        String raw_id = req.getParameter("id");
        int userId = 0;
        if (raw_id != null) {
            userId = Integer.parseInt(raw_id);
        }
        UserDAO udb = new UserDAO();
        User u = udb.getUserById(userId);
        req.setAttribute("user", u);
        req.getRequestDispatcher("./views/Account/edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(req.getParameter("userId"));
            String fullName = req.getParameter("fullName");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String pass = req.getParameter("password");
            if (fullName == null || fullName.trim().isEmpty()
                    || email == null || email.trim().isEmpty()) {

                req.setAttribute("error", "Full name and email are required");
                doGet(req, resp);
                return;
            }
            if (pass == null || pass.trim().isEmpty()) {
                req.setAttribute("error", "Password are required");
                doGet(req, resp);
                return;
            }
            User u = new User();
            u.setPassword(pass);
            u.setUserId(userId);
            u.setFullName(fullName.trim());
            u.setEmail(email.trim());
            u.setPhone(phone);

            UserDAO udb = new UserDAO();

            udb.updateUser(u);

            resp.sendRedirect(req.getContextPath() + "/Profile");

        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid input data");
            doGet(req, resp);
        }
    }

}
