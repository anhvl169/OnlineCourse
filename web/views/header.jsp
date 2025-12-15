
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
        <header>
            <div class="container nav-container">
                <div class="logo">
                    <!-- Bạn thay đường dẫn logo của bạn vào đây -->
                    <img src="images/logo/logo.png" alt="PRJ301 Logo" onerror="this.style.display='none'; this.nextElementSibling.style.display='block'">
                    <h2 style="display:none; color: #fca311;">PRJ301</h2>
                </div>
                <nav>
                    <ul>
                        <li><a href="${pageContext.request.contextPath}/home">Trang chủ</a></li>
                        <li><a href="${pageContext.request.contextPath}/CourseList">Khoá học</a></li>
                        <li><a href="#">Giới thiệu</a></li>
                            <c:choose>
                                <c:when test="${sessionScope.account.role.roleName eq 'Admin'}">
                                <li><a href="${pageContext.request.contextPath}/Admin-dashboard">Admin Dashbroad</a></li>
                                <li><a href="${pageContext.request.contextPath}/Teacher-dashboard">Teacher Dashbroad</a></li>
                                </c:when>
                                <c:when test="${sessionScope.account.role.roleName eq 'Teacher'}">
                                <li><a href="${pageContext.request.contextPath}/Teacher-dashboard">Teacher Dashbroad</a></li>
                                </c:when>
                            </c:choose>

                        <c:choose>
                            <c:when test="${sessionScope.account != null}">
                                <li><a href="${pageContext.request.contextPath}/Profile">${sessionScope.account.fullName}</a></li>
                                <li><a href="${pageContext.request.contextPath}/logout">Đăng xuất</a></li>
                                </c:when>

                            <c:otherwise>
                                <li><a href="${pageContext.request.contextPath}/login">Đăng nhập</a></li>
                                <li><a href="${pageContext.request.contextPath}/register">Đăng ký</a></li>
                                </c:otherwise>
                            </c:choose>
                    </ul>
                </nav>
            </div>
        </header>
        <!-- Nhúng JS -->
        <script src="js/style.js"></script>
    </body>
</html>