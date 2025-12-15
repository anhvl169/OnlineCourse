/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.user;

import controller.BaseRequiredAuthenticationController;
import dal.RoleDAO;
import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import model.Role;
import model.User;

/**
 * chức năng edit account và sửa role của admin
 *
 * @author vulea
 */
public class EditAccount extends BaseRequiredAuthenticationController {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
        if (!account.getRole().getRoleName().equals("Admin")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }
        try {
            int userId = Integer.parseInt(req.getParameter("userId"));
            String fullName = req.getParameter("fullName");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");

            int roleId = Integer.parseInt(req.getParameter("roleId"));
            if (fullName == null || fullName.trim().isEmpty()
                    || email == null || email.trim().isEmpty()) {

                req.setAttribute("error", "Full name and email are required");
                doGet(req, resp, account);
                return;
            }
            User u = new User();

            u.setUserId(userId);
            u.setFullName(fullName.trim());
            u.setEmail(email.trim());
            u.setPhone(phone);

            UserDAO udb = new UserDAO();

            Role r = new Role();
            r.setRoleId(roleId);
            u.setRole(r);

            udb.updateUserByAd(u);

            resp.sendRedirect(req.getContextPath() + "/Admin-dashboard?tab=accounts");

        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid input data");
            doGet(req, resp, account);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException {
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

        UserDAO udb = new UserDAO();
        RoleDAO rdb = new RoleDAO();

        ArrayList<Role> roleList = rdb.getAllRole();
        req.setAttribute("roleList", roleList);

        User u = udb.getUserById(userId);
        req.setAttribute("user", u);
        req.getRequestDispatcher("./views/Admin/editAccount.jsp").forward(req, resp);
    }

}
