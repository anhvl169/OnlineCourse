package controller.teacher;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import controller.BaseRequiredAuthenticationController;
import dal.CourseDAO;
import dal.StatsDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.List;
import model.Category;
import model.CourseView;
import model.User;

/**
 *
 * @author vulea
 */
public class TeacherDashboard extends BaseRequiredAuthenticationController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        if (account.getRole().getRoleName().equals("Student")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
            return;
        }
        String tab = req.getParameter("tab");
        if (tab == null) {
            tab = "overview"; // tab mặc định
        }
        switch (tab) {
            case "courses":
                searchCourse(req, account);
                break;

            case "accounts":
                searchAccount(req, account);
                break;

            default:
                // Tổng quan
                loadOverview(req, account);
                break;
        }

        req.setAttribute("activeTab", tab);
        req.getRequestDispatcher("./views/Teacher/dashboard.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp, User account)
            throws ServletException, IOException {
        if (account.getRole().getRoleName().equals("Student")) {
            req.setAttribute("message", "Bạn không có quyền sử dụng chức năng này");
            req.getRequestDispatcher("./views/error/ErrorNotify.jsp").forward(req, resp);
        }
    }

    private void loadOverview(HttpServletRequest request, User account) {

        StatsDAO sdb = new StatsDAO();
        int year = LocalDate.now().getYear();

        request.setAttribute("year", year);

        request.setAttribute("monthlyRevenue", sdb.getMonthlyRevenueOfTeacher(account.getUserId(), year));

        request.setAttribute("yearlyRevenue", sdb.getYearlyRevenueOfTeacher(account.getUserId(), year));

        request.setAttribute("courseRevenues", sdb.getRevenueByCourseOfTeacher(account.getUserId()));
    }

    private void searchCourse(HttpServletRequest req, User account) {

        String cname = req.getParameter("cname");
        String rawCateId = req.getParameter("cateId");

        int cateId = 0;
        if (rawCateId != null && !rawCateId.isBlank()) {
            cateId = Integer.parseInt(rawCateId);
        }

        CourseDAO cdb = new CourseDAO();

        List<Category> cateList = cdb.getAllCate();
        cateList.add(0, new Category(0, "All"));

        List<CourseView> courses = cdb.getCoursesByAuthorId(account.getUserId(), cname, cateId);

        req.setAttribute("cname", cname);
        req.setAttribute("cateId", cateId);

        req.setAttribute("courses", courses);
        req.setAttribute("catelist", cateList);
    }

    private void searchAccount(HttpServletRequest req, User account) {

        String cname = req.getParameter("cname");
        String rawCateId = req.getParameter("cateId");

        int cateId = 0;
        if (rawCateId != null && !rawCateId.isBlank()) {
            cateId = Integer.parseInt(rawCateId);
        }

        CourseDAO cdb = new CourseDAO();

        List<Category> cateList = cdb.getAllCate();
        cateList.add(0, new Category(0, "All"));

        List<CourseView> courses = cdb.getCoursesByAuthorId(account.getUserId(), cname, cateId);

        req.setAttribute("cname", cname);
        req.setAttribute("cateId", cateId);

        req.setAttribute("courses", courses);
        req.setAttribute("catelist", cateList);
    }
}
