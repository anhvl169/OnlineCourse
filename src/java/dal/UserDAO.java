package dal;

import model.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Role;

public class UserDAO extends DBContext {

    // 1. Hàm Login: Trả về User object nếu đúng, null nếu sai
    public User login(String email, String password) {
        String sql = "SELECT [user_id],full_name,email,[password],phone,u.[role_id],r.role_name,[status]\n"
                + "FROM Users u \n"
                + "Inner join Roles r On r.role_id = u.role_id\n"
                + "WHERE email = ? AND password = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, email);
            st.setString(2, password); // Lưu ý: Nếu có mã hóa MD5 thì phải mã hóa 'password' trước khi so sánh
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                User u = new User();
                Role r = new Role();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPhone(rs.getString("phone"));
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                u.setRole(r);
                u.setStatus(rs.getBoolean("status"));
                return u;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    // 2. Hàm kiểm tra Email đã tồn tại chưa
    public boolean checkDuplicateEmail(String email) {
        String sql = "SELECT * FROM Users WHERE email = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, email);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return true; // Đã tồn tại
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return false; // Chưa tồn tại
    }

    // 3. Hàm Đăng ký (Register)
    public void register(String fullName, String email, String password, String phone) {
        String sql = "INSERT INTO Users (full_name, email, password, phone, role_id, status) VALUES (?, ?, ?, ?, 2, 1)";
        // Mặc định role_id = 2 (Student), status = 1 (Active)
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, fullName);
            st.setString(2, email);
            st.setString(3, password);
            st.setString(4, phone);
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void CreateA(User u) {
        String sql = "INSERT INTO Users (full_name, email, password, phone, role_id, status) VALUES (?, ?, 123, ?, ?, 1)";
        // Mặc định role_id = 2 (Student), status = 1 (Active)
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, u.getFullName());
            st.setString(2, u.getEmail());
            st.setString(3, u.getPhone());
            st.setInt(4, u.getRole().getRoleId());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void updateUserByAd(User u) {
        String sql = "UPDATE Users\n"
                + "        SET full_name = ?, email = ?, phone = ?, role_id = ?\n"
                + "        WHERE user_id = ?";

        try (PreparedStatement stm = connection.prepareStatement(sql)) {

            stm.setString(1, u.getFullName());
            stm.setString(2, u.getEmail());
            stm.setString(3, u.getPhone());
            stm.setInt(4, u.getRole().getRoleId());
            stm.setInt(5, u.getUserId());

            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateUser(User u) {
        String sql = "UPDATE Users\n"
                + "        SET full_name = ?, email = ?, phone = ?,[password] = ?\n"
                + "        WHERE user_id = ?";

        try (PreparedStatement stm = connection.prepareStatement(sql)) {

            stm.setString(1, u.getFullName());
            stm.setString(2, u.getEmail());
            stm.setString(3, u.getPhone());
            stm.setString(4, u.getPassword());
            stm.setInt(5, u.getUserId());
            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deactivateUser(int userId) {
        String sql = "UPDATE Users SET status = 0 WHERE user_id = ?";

        try (PreparedStatement stm = connection.prepareStatement(sql)) {

            stm.setInt(1, userId);
            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void activateUser(int userId) {
        String sql = "UPDATE Users SET status = 1 WHERE user_id = ?";

        try (PreparedStatement stm = connection.prepareStatement(sql)) {

            stm.setInt(1, userId);
            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<User> searchUser(String username, int roleId) {
        String sql = "SELECT [user_id],full_name,email,[password],phone,u.[role_id],r.role_name,[status]"
                + "FROM Users u \n"
                + "Inner join Roles r On r.role_id = u.role_id\n";
        List<User> alluser = new ArrayList<>();
        try {
            if (username != null && !username.trim().isEmpty()) {
                sql += " And u.full_name like ?";
            }

            if (roleId != 0) {
                sql += " AND u.[role_id] = ?";
            }
            PreparedStatement stm = connection.prepareStatement(sql);
            int paramIndex = 1;

            if (username != null && !username.trim().isEmpty()) {
                stm.setString(paramIndex++, "%" + username + "%");
            }

            if (roleId != 0) {
                stm.setInt(paramIndex++, roleId);
            }
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                User u = new User();
                Role r = new Role();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPhone(rs.getString("phone"));
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                u.setRole(r);
                u.setStatus(rs.getBoolean("status"));
                alluser.add(u);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return alluser;
    }

    public List<User> getAllUser() {
        String sql = "SELECT [user_id],full_name,email,[password],phone,u.[role_id],r.role_name,[status]"
                + "FROM Users u \n"
                + "Inner join Roles r On r.role_id = u.role_id\n";
        List<User> alluser = new ArrayList<>();
        try {
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                User u = new User();
                Role r = new Role();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPhone(rs.getString("phone"));
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                u.setRole(r);
                u.setStatus(rs.getBoolean("status"));
                alluser.add(u);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return alluser;
    }

    public List<User> getAllAuthor() {
        String sql = "SELECT [user_id],full_name,email,[password],phone,u.[role_id],r.role_name,[status]\n"
                + "FROM Users u\n"
                + "Inner join Roles r On r.role_id = u.role_id\n"
                + "WHere u.role_id != 2\n";
        List<User> alluser = new ArrayList<>();
        try {
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                User u = new User();
                Role r = new Role();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPhone(rs.getString("phone"));
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                u.setRole(r);
                u.setStatus(rs.getBoolean("status"));
                alluser.add(u);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return alluser;
    }

    public boolean deleteAcc(int userId) {
        String sql = "DELETE FROM [Users]\n"
                + "      WHERE [user_id] = ?";

        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            return st.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public User getUserById(int id) {
        String sql = "SELECT u.*, r.role_name\n"
                + "        FROM Users u JOIN Roles r ON u.role_id = r.role_id\n"
                + "        WHERE u.[user_id] = ?";

        try {
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                Role r = new Role();
                r.setRoleId(rs.getInt("role_id"));
                r.setRoleName(rs.getString("role_name"));
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPhone(rs.getString("phone"));
                u.setRole(r);
                u.setStatus(rs.getBoolean("status"));
                return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
