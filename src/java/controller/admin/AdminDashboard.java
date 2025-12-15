/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import dal.RoleDAO;
import dal.StatsDAO;
import dal.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.List;
import model.Category;
import model.Course;
import model.Role;
import model.User;

/**
 *
 * @author vulea
 */
public class AdminDashboard extends BaseRequiredAuthenticationController {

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

        String tab = req.getParameter("tab");
        String message = req.getParameter("message");
        String raw_id = req.getParameter("id");
        if (tab == null) {
            tab = "overview"; // tab mặc định
        }
        int id = 0;
        if (raw_id != null) {
            id = Integer.parseInt(raw_id);
            req.setAttribute("id", id);
        }

        if (message != null) {
            req.setAttribute("message", message);
        }

        switch (tab) {
            case "courses":
                searchCourse(req);
                break;

            case "accounts":
                searchAccount(req);
                break;

            default:
                // Tổng quan
                loadOverview(req);
                break;
        }

        req.setAttribute("activeTab", tab);

        req.getRequestDispatcher("./views/Admin/dashboard.jsp").forward(req, resp);
    }

    private void loadOverview(HttpServletRequest request) {

        StatsDAO sdb = new StatsDAO();
        int year = LocalDate.now().getYear();

        request.setAttribute("totalUsers", sdb.countUsers());
        request.setAttribute("totalCourses", sdb.countCourses());

        request.setAttribute("year", year);
        request.setAttribute("monthlyRevenueMap", sdb.getMonthlyRevenueByYear(year));
        
        request.setAttribute("monthlyRevenue", sdb.getRevenueByYear(year));
        request.setAttribute("yearlyRevenue", sdb.getRevenueByYear(year));
        
        request.setAttribute("trendingCourses", sdb.getTrendingCoursesByMonth(LocalDate.now().getMonthValue(), year));
    }

    private void searchCourse(HttpServletRequest req) {

        String cname = req.getParameter("cname");
        String rawCateId = req.getParameter("cateId");

        int cateId = 0;
        if (rawCateId != null && !rawCateId.isBlank()) {
            cateId = Integer.parseInt(rawCateId);
        }

        CourseDAO cdb = new CourseDAO();

        List<Category> cateList = cdb.getAllCate();
        cateList.add(0, new Category(0, "All"));

        List<Course> courses = cdb.getAllCourses(cname, cateId);

        req.setAttribute("cname", cname);
        req.setAttribute("cateId", cateId);

        req.setAttribute("courses", courses);
        req.setAttribute("catelist", cateList);
    }

    private void searchAccount(HttpServletRequest req) {

        String uname = req.getParameter("uname");
        String rawRoleId = req.getParameter("roleId");

        int roleId = 0;
        if (rawRoleId != null && !rawRoleId.isBlank()) {
            roleId = Integer.parseInt(rawRoleId);
        }

        UserDAO udb = new UserDAO();
        RoleDAO rdb = new RoleDAO();

        List<User> userList = udb.searchUser(uname, roleId);
        List<Role> roleList = rdb.getAllRole();
        roleList.add(0, new Role(0, "All Role"));

        req.setAttribute("uname", uname);
        req.setAttribute("roleId", roleId);

        req.setAttribute("userList", userList);
        req.setAttribute("roleList", roleList);
    }

}
