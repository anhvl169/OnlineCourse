package dal;

import model.Enrollment;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderDAO extends DBContext {

    // Hàm lưu thông tin đăng ký vào bảng Enrollments
    public void insertEnrollment(int userId, int courseId, double price) {
        String sql = "INSERT INTO Enrollments (user_id, course_id, enroll_date, total_price, status) VALUES (?, ?, GETDATE(), ?, 'Paid')";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, courseId);
            st.setDouble(3, price);
            // Giả sử đăng ký là thành công luôn (Paid), nếu cần thanh toán sau thì để 'Pending'
            
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Lỗi insert order: " + e);
        }
    }
    
    // Bạn có thể viết thêm hàm: checkUserHasEnrolled(userId, courseId)
    // Để kiểm tra xem sinh viên đã mua khóa này chưa, tránh mua trùng.
    public boolean isEnrolled(int userId, int courseId) {
        String sql = "SELECT * FROM Enrollments WHERE user_id = ? AND course_id = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, courseId);
            return st.executeQuery().next();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return false;
    }

}