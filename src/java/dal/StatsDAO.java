/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Course;
import model.CourseRevenue;

/**
 *
 * @author vulea
 */
public class StatsDAO extends DBContext {

    public int countUsers() {
        String sql = "SELECT COUNT(*) FROM Users WHERE status = 1";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int countCourses() {
        String sql = "SELECT COUNT(*) FROM Courses WHERE status = 1";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<Course> getTrendingCoursesByMonth(int month, int year) {

        List<Course> list = new ArrayList<>();

        String sql = "        SELECT TOP 5 c.*, COUNT(e.enrollment_id) AS enroll_count\n"
                + "        FROM Enrollments e\n"
                + "        JOIN Courses c ON e.course_id = c.course_id\n"
                + "        WHERE MONTH(e.enroll_date) = ?\n"
                + "          AND YEAR(e.enroll_date) = ?\n"
                + "          AND e.status = 'Paid'\n"
                + "        GROUP BY c.course_id, c.title, c.description, c.price,\n"
                + "                 c.image_url, c.category_id, c.author_id,\n"
                + "                 c.created_date, c.status\n"
                + "        ORDER BY enroll_count DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, month);
            ps.setInt(2, year);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public double getRevenueByMonth(int month, int year) {

        String sql = "        SELECT ISNULL(SUM(total_price), 0)\n"
                + "        FROM Enrollments\n"
                + "        WHERE MONTH(enroll_date) = ?\n"
                + "          AND YEAR(enroll_date) = ?\n"
                + "          AND status = 'Paid'";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, month);
            ps.setInt(2, year);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getRevenueByYear(int year) {

        String sql = "        SELECT ISNULL(SUM(total_price), 0)\n"
                + "        FROM Enrollments\n"
                + "        WHERE YEAR(enroll_date) = ?\n"
                + "          AND status = 'Paid'";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, year);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Map<Integer, Double> getMonthlyRevenueByYear(int year) {

        Map<Integer, Double> data = new LinkedHashMap<>();

        String sql = "        SELECT MONTH(enroll_date) AS m,\n"
                + "               SUM(total_price) AS revenue\n"
                + "        FROM Enrollments\n"
                + "        WHERE YEAR(enroll_date) = ?\n"
                + "          AND status = 'Paid'\n"
                + "        GROUP BY MONTH(enroll_date)\n"
                + "        ORDER BY m";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, year);
            ResultSet rs = ps.executeQuery();

            // mặc định 12 tháng = 0
            for (int i = 1; i <= 12; i++) {
                data.put(i, 0.0);
            }

            while (rs.next()) {
                data.put(rs.getInt("m"), rs.getDouble("revenue"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    public List<CourseRevenue> getRevenueByCourseOfTeacher(int teacherId) {
        List<CourseRevenue> list = new ArrayList<>();

        String sql = """
        SELECT c.course_id,
               c.title,
               COUNT(e.enrollment_id) AS totalStudents,
               SUM(e.total_price) AS revenue
        FROM Courses c
        LEFT JOIN Enrollments e 
            ON c.course_id = e.course_id
           AND e.status = 'Paid'
        WHERE c.author_id = ?
        GROUP BY c.course_id, c.title
        ORDER BY revenue DESC
    """;

        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            stm.setInt(1, teacherId);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                CourseRevenue cr = new CourseRevenue();
                cr.setCourseId(rs.getInt("course_id"));
                cr.setTitle(rs.getString("title"));
                cr.setTotalStudents(rs.getInt("totalStudents"));
                cr.setRevenue(rs.getDouble("revenue"));
                list.add(cr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Map<Integer, Double> getMonthlyRevenueOfTeacher(int teacherId, int year) {
        Map<Integer, Double> map = new LinkedHashMap<>();

        // khởi tạo đủ 12 tháng
        for (int i = 1; i <= 12; i++) {
            map.put(i, 0.0);
        }

        String sql = """
        SELECT MONTH(e.enroll_date) AS month,
               SUM(e.total_price) AS revenue
        FROM Enrollments e
        JOIN Courses c ON e.course_id = c.course_id
        WHERE c.author_id = ?
          AND e.status = 'Paid'
          AND YEAR(e.enroll_date) = ?
        GROUP BY MONTH(e.enroll_date)
        ORDER BY month
    """;

        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            stm.setInt(1, teacherId);
            stm.setInt(2, year);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                map.put(rs.getInt("month"), rs.getDouble("revenue"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    public double getYearlyRevenueOfTeacher(int teacherId, int year) {
        String sql = """
        SELECT SUM(e.total_price)
        FROM Enrollments e
        JOIN Courses c ON e.course_id = c.course_id
        WHERE c.author_id = ?
          AND e.status = 'Paid'
          AND YEAR(e.enroll_date) = ?
    """;

        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            stm.setInt(1, teacherId);
            stm.setInt(2, year);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
