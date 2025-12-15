package controller;

import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Dòng này chính là đích đến của action="signup" bên JSP
@WebServlet(name = "SignUpServlet", urlPatterns = {"/signup"})
public class SignUpServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Xử lý tiếng Việt
        request.setCharacterEncoding("UTF-8");

        // 1. Lấy dữ liệu từ JSP
        String fullName = request.getParameter("fullname");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String pass = request.getParameter("password");
        String rePass = request.getParameter("repassword");

        // 2. Kiểm tra mật khẩu
        if (!pass.equals(rePass)) {
            request.setAttribute("mess", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("./views/login.jsp").forward(request, response);
            return;
        }

        // 3. Gọi DAO xử lý đăng ký
        UserDAO dao = new UserDAO();
        if (dao.checkDuplicateEmail(email)) {
            request.setAttribute("mess", "Email đã tồn tại!");
            request.getRequestDispatcher("./views/login.jsp").forward(request, response);
        } else {
            dao.register(fullName, email, pass, phone);
            request.setAttribute("mess", "Đăng ký thành công! Hãy đăng nhập.");
            request.getRequestDispatcher("./views/login.jsp").forward(request, response);
        }
    }
}
