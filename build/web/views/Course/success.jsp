<%-- 
    Document   : success
    Created on : Dec 10, 2025, 3:46:21 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
        <title>Success Enroll</title>
    </head>
    <body>
        <div class="container mt-5">
            <div style="margin-bottom: 30px">
                <jsp:include page="../header.jsp"/>
            </div>
            <div class="alert alert-success text-center fw-bold">
                ${message}
            </div>

            <div class="card shadow p-4">
                <h3 class="text-center mb-3">Thông tin đơn hàng</h3>

                <p><strong>Khóa học:</strong> ${course.title}</p>
                <p><strong>Giá tiền:</strong> ${price} đ</p>

                <hr>

                <div class="text-center mt-3">
                    <a href="${pageContext.request.contextPath}/Profile"
                       class="btn btn-primary fw-bold">
                        Xem khóa học của tôi
                    </a>
                </div>
            </div>

        </div>
    </body>
</html>
