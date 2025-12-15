<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng nhập & Đăng ký - Online Course</title>
    
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #74ebd5 0%, #ACB6E5 100%);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        
        .container {
            background-color: #fff;
            width: 900px;
            height: 550px;
            display: flex;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            border-radius: 12px;
            overflow: hidden;
        }

        /* Chia cột */
        .col-login, .col-signup {
            flex: 1;
            padding: 40px;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .col-login {
            background-color: #ffffff;
            border-right: 1px solid #eee;
        }

        .col-signup {
            background-color: #f9f9f9;
        }

        h2 {
            margin-bottom: 20px;
            color: #333;
            text-align: center;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        /* Form styling */
        .form-group {
            margin-bottom: 15px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 5px;
            color: #666;
            font-size: 14px;
        }

        .form-group input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            outline: none;
            transition: 0.3s;
        }

        .form-group input:focus {
            border-color: #74ebd5;
            box-shadow: 0 0 5px rgba(116, 235, 213, 0.5);
        }

        /* Buttons */
        .btn {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
            font-weight: bold;
            color: white;
            transition: 0.3s;
            margin-top: 10px;
        }

        .btn-login {
            background-color: #4facfe;
            background-image: linear-gradient(to right, #4facfe 0%, #00f2fe 100%);
        }
        .btn-login:hover { opacity: 0.9; }

        .btn-signup {
            background-color: #43e97b;
            background-image: linear-gradient(to right, #43e97b 0%, #38f9d7 100%);
        }
        .btn-signup:hover { opacity: 0.9; }

        /* Error Message */
        .alert-error {
            color: red;
            background-color: #ffe6e6;
            padding: 10px;
            border-radius: 5px;
            text-align: center;
            margin-bottom: 20px;
            border: 1px solid #ffcccc;
            display: ${not empty mess ? 'block' : 'none'}; /* Chỉ hiện khi có lỗi */
        }
        
        .note {
            text-align: center;
            font-size: 12px;
            color: #888;
            margin-top: 15px;
        }
    </style>
</head>
<body>

    <div class="container">
        <!-- ========================================= -->
        <!-- CỘT BÊN TRÁI: ĐĂNG NHẬP (LOGIN)           -->
        <!-- ========================================= -->
        <div class="col-login">
            <h2>Đăng Nhập</h2>
            
            <!-- Hiển thị lỗi nếu có -->
            <div class="alert-error">${mess}</div>

            <form action="login" method="post">
                <div class="form-group">
                    <label>Email</label>
                    <input type="email" name="email" placeholder="Nhập email của bạn..." required>
                </div>
                
                <div class="form-group">
                    <label>Mật khẩu</label>
                    <input type="password" name="password" placeholder="Nhập mật khẩu..." required>
                </div>
                
                <button type="submit" class="btn btn-login">ĐĂNG NHẬP</button>
                
                <p class="note">Quên mật khẩu? Liên hệ Admin.</p>
            </form>
        </div>

        <!-- ========================================= -->
        <!-- CỘT BÊN PHẢI: ĐĂNG KÝ (SIGN UP)           -->
        <!-- ========================================= -->
        <div class="col-signup">
            <h2>Đăng Ký Mới</h2>
            
            <form action="signup" method="post">
                <div class="form-group">
                    <label>Họ và tên</label>
                    <input type="text" name="fullname" placeholder="VD: Nguyễn Văn A" required>
                </div>
                
                <div class="form-group">
                    <label>Email</label>
                    <input type="email" name="email" placeholder="email@example.com" required>
                </div>

                <div class="form-group">
                    <label>Số điện thoại</label>
                    <input type="text" name="phone" placeholder="090xxxxxxx" required>
                </div>
                
                <div class="form-group">
                    <label>Mật khẩu</label>
                    <input type="password" name="password" placeholder="Tạo mật khẩu" required>
                </div>
                
                <div class="form-group">
                    <label>Nhập lại mật khẩu</label>
                    <input type="password" name="repassword" placeholder="Xác nhận mật khẩu" required>
                </div>
                
                <button type="submit" class="btn btn-signup">ĐĂNG KÝ NGAY</button>
            </form>
        </div>
    </div>

</body>
</html>