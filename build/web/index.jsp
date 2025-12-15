<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Khóa Học Online</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <!-- Nhúng CSS -->
        <link rel="stylesheet" href="css/style.css" type="text/css"/>

        <!-- Nhúng FontAwesome cho icon -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

        <!-- Nhúng Google Fonts (Roboto cho văn bản thường, Dancing Script cho chữ viết tay) -->
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        <link href="https://fonts.googleapis.com/css2?family=Dancing+Script:wght@700&family=Roboto:wght@300;400;700;900&display=swap" rel="stylesheet">
    </head>
    <body>

        <!-- Header / Navbar -->
        <div style="margin-bottom: 30px">
            <jsp:include page="views/header.jsp"/>
        </div>

        <!-- Main Content -->
        <main>
            <!-- Top Headline -->
            <section class="headline text-center">
                <h3>Nhiệm vụ đào tạo của PRJ301</h3>
                <h1>Học KHOẺ, Giá RẺ</h1>
            </section>

            <!-- Hero Section -->
            <section class="container hero-section">
                <!-- Cột trái: Text và thông tin liên hệ -->
                <div class="left-col">
                    <div class="big-typography">
                        <span class="orange-text">HỌC KHOẺ</span><br>
                        <span class="orange-text">GIÁ RẺ</span>
                    </div>

                    <div class="script-typography">
                        PRJ301 Academy
                    </div>

                    <div class="subtitle">
                        FRESHER & JUNIOR
                    </div>

                    <div class="contact-info">
                        <div class="contact-item">
                            <i class="fa-solid fa-phone"></i>
                            <span>0359-928-446</span>
                        </div>
                        <div class="contact-item">
                            <i class="fa-solid fa-envelope"></i>
                            <span>ndhung.work@gmail.com</span>
                        </div>
                        <div class="contact-item">
                            <i class="fa-solid fa-globe"></i>
                            <span>www.onlinecourse.edu.vn</span>
                        </div>
                    </div>

                    <!-- Các hình trang trí nhỏ -->
                    <div class="deco-diamond d1"></div>
                    <div class="deco-diamond d2"></div>
                </div>

                <!-- Cột phải: Hình ảnh collage -->
                <div class="right-col">
                    <!-- Đây là chỗ chứa ảnh ghép các hình lục giác. 
                         Trong thực tế bạn nên cắt ảnh từ photoshop. 
                         Ở đây tôi dùng placeholder -->
                    <div class="image-collage-placeholder">
                        <!-- Giả lập hình ảnh background -->
                        <img src="https://images.unsplash.com/photo-1522202176988-66273c2fd55f?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80" alt="Collage Banner" class="main-img">
                    </div>

                    <!-- Badge khuyến mãi 35% (Hình lục giác màu cam) -->
                    <div class="hexagon-badge">
                        <div class="badge-content">
                            <p>HỌC PHÍ RẺ ĐẾN</p>
                            <h2>35%</h2>
                        </div>
                    </div>
                </div>
            </section>

            <!-- CTA Button -->
            <div class="cta-container text-center">
                <button id="btnRegister" class="btn-yellow">Đăng kí khóa học ngay</button>
            </div>
        </main>

        <!-- Nhúng JS -->
        <script src="js/style.js"></script>
    </body>
</html>