package dal;

import model.Course;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import model.CourseView;
import model.StudentEnroll;

public class CourseDAO extends DBContext {

    // 1. Lấy tất cả khóa học (Cho trang chủ/Trang danh sách)
    public List<Course> getAllCourses(String cname, int cateId) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT course_id,title,[description],[price],[image_url],[category_id],[author_id],[created_date],[status]\n"
                + "  FROM Courses c\n"
                + "  where 1=1\n";
        try {
            if (cname != null && !cname.trim().isEmpty()) {
                sql += " And c.title like ?";
            }

            if (cateId != 0) {
                sql += " AND c.category_id = ?";
            }
            PreparedStatement stm = connection.prepareStatement(sql);
            int paramIndex = 1;

            if (cname != null && !cname.trim().isEmpty()) {
                stm.setString(paramIndex++, "%" + cname + "%");
            }

            if (cateId != 0) {
                stm.setInt(paramIndex++, cateId);
            }

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                c.setCategoryId(rs.getInt("category_id"));
                c.setAuthorId(rs.getInt("author_id"));
                c.setCreatedDate(rs.getDate("created_date"));
                c.setStatus(rs.getBoolean("status"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    // 2. Lấy chi tiết 1 khóa học theo ID (Cho trang Course Detail)
    public Course getCourseByID(int id) {
        String sql = "SELECT * FROM Courses WHERE course_id = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                c.setCategoryId(rs.getInt("category_id"));
                c.setAuthorId(rs.getInt("author_id"));
                c.setCreatedDate(rs.getDate("created_date"));
                c.setStatus(rs.getBoolean("status"));
                return c;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    // 3. Tìm kiếm khóa học theo Tên
    public List<Course> searchCourses(String keyword) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM Courses WHERE title LIKE ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, "%" + keyword + "%"); // Tìm gần đúng
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                // ... (set các thuộc tính khác tương tự hàm getAll)
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    // 4. Thêm khóa học mới (Chức năng cho Admin/Giáo viên)
    public void addCourse(Course c) {
        String sql = "INSERT INTO Courses (title, description, price, image_url, category_id, author_id, created_date, status) VALUES (?, ?, ?, ?, ?, ?, GETDATE(), ?)";
        try {
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setString(1, c.getTitle());
            stm.setString(2, c.getDescription());
            stm.setDouble(3, c.getPrice());
            stm.setString(4, c.getImageUrl());
            stm.setInt(5, c.getCategoryId());
            stm.setInt(6, c.getAuthorId());
            stm.setBoolean(7, c.isStatus());
            stm.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 5. Xóa khóa học (Xóa cứng)
    public void deleteCourse(int id) {
        String sql = "DELETE FROM Courses WHERE course_id = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 6. Cập nhật khóa học
    public void updateCourse(Course c) {
        String sql = "UPDATE Courses SET title=?, description=?, price=?, image_url=?, category_id=?, status=? WHERE course_id=?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, c.getTitle());
            st.setString(2, c.getDescription());
            st.setDouble(3, c.getPrice());
            st.setString(4, c.getImageUrl());
            st.setInt(5, c.getCategoryId());
            st.setBoolean(6, c.isStatus());
            st.setInt(7, c.getCourseId());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public List<Category> getAllCate() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM Categories";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Category c = new Category();
                c.setCategoryId(rs.getInt("category_id"));
                c.setCategoryName(rs.getString("category_name"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public List<Course> getCoursesByAccountId(int userId) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT *\n"
                + "FROM Enrollments en\n"
                + "Inner Join Courses c ON c.course_id = en.course_id\n"
                + "Where [user_id]= ?";
        try {
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, userId);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                c.setCategoryId(rs.getInt("category_id"));
                c.setAuthorId(rs.getInt("author_id"));
                c.setCreatedDate(rs.getDate("created_date"));
                c.setStatus(rs.getBoolean("status"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public List<CourseView> getCoursesByAuthorId(int userId, String cname, int cateId) {
        List<CourseView> list = new ArrayList<>();

        String sql = "SELECT * FROM Courses WHERE author_id = ?";

        if (cname != null && !cname.trim().isEmpty()) {
            sql += " AND title LIKE ?";
        }
        if (cateId != 0) {
            sql += " AND category_id = ?";
        }

        try (PreparedStatement stm = connection.prepareStatement(sql)) {
            int index = 1;
            stm.setInt(index++, userId);

            if (cname != null && !cname.trim().isEmpty()) {
                stm.setString(index++, "%" + cname + "%");
            }
            if (cateId != 0) {
                stm.setInt(index++, cateId);
            }

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                CourseView c = new CourseView();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("title"));
                c.setDescription(rs.getString("description"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));
                c.setCategoryId(rs.getInt("category_id"));
                c.setAuthorId(rs.getInt("author_id"));
                c.setCreatedDate(rs.getDate("created_date"));
                c.setStatus(rs.getBoolean("status"));

                // lấy học sinh cho từng course
                c.setStudents(getStudentsByCourse(c.getCourseId()));

                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private List<StudentEnroll> getStudentsByCourse(int courseId) {
        List<StudentEnroll> list = new ArrayList<>();
        String sql = """
            SELECT u.user_id, u.full_name, u.email, e.enroll_date, e.status
            FROM Enrollments e
            JOIN Users u ON e.user_id = u.user_id
            WHERE e.course_id = ? AND u.role_id = 2
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                StudentEnroll s = new StudentEnroll();
                s.setUserId(rs.getInt("user_id"));
                s.setFullName(rs.getString("full_name"));
                s.setEmail(rs.getString("email"));
                s.setEnrollDate(rs.getDate("enroll_date"));
                s.setStatus(rs.getString("status"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
