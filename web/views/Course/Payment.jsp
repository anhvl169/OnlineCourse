<%-- 
    Document   : Payment
    Created on : Dec 10, 2025, 3:10:51 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Thanh toán hóa đơn</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    </head>

    <body class="bg-light">
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <div class="container py-5">

            <div class="row justify-content-center">
                <div class="col-md-8">

                    <div class="card shadow-lg">
                        <div class="card-header bg-danger text-white text-center fw-bold">
                            THÔNG TIN THANH TOÁN
                        </div>

                        <div class="card-body">

                            <!-- Thông tin hóa đơn -->
                            <h5 class="mb-3">Hóa đơn của bạn</h5>

                            <div class="d-flex align-items-center mb-3">
                                <img src="${course.imageUrl}" alt="course"
                                     style="width: 120px; border-radius: 8px; margin-right: 20px;">
                                <div>
                                    <h6>${course.title}</h6>
                                    <p class="text-muted mb-0">
                                        Danh mục: ${course.categoryId}
                                    </p>
                                </div>
                            </div>

                            <hr>

                            <h5 class="text-end text-danger fw-bold">
                                Tổng tiền: 
                                <span>
                                    <c:out value="${course.price}"/> đ
                                </span>
                            </h5>

                            <hr>

                            <!-- QR Code -->
                            <h5 class="mb-3">Quét mã QR để thanh toán</h5>

                            <div class="text-center mb-4">
                                <img src="https://api.qrserver.com/v1/create-qr-code/?size=230x230&data=Thanh%20toan%20khoa%20hoc%20${course.courseId}"
                                     class="rounded shadow" />
                            </div>

                            <!-- Nút xác nhận -->
                            <form action="${pageContext.request.contextPath}/ConfirmPayment" method="post">
                                <input type="hidden" name="courseId" value="${course.courseId}" />
                                <button class="btn btn-success w-100 fw-bold">
                                    XÁC NHẬN THANH TOÁN
                                </button>
                            </form>

                        </div>
                    </div>

                </div>
            </div>

        </div>

    </body>
</html>
