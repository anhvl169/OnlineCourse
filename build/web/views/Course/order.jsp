<%-- 
    Document   : order
    Created on : Dec 10, 2025, 2:07:55 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<html>
    <head>
        <title>Giỏ hàng</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

        <style>
            .cart-item-img {
                width: 120px;
                height: 120px;
                object-fit: cover;
                border-radius: 6px;
            }
            .qty-btn {
                width: 32px;
                height: 32px;
                border: 1px solid #ccc;
                background: #fff;
            }
            .note-box {
                height: 150px;
                resize: none;
            }
        </style>
    </head>

    <body class="bg-light">
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <div class="container py-4">
            <h4 class="mb-3 fw-bold">Giỏ hàng của bạn</h4>

            <div class="row">
                <!-- LEFT SIDE: COURSE LIST -->
                <div class="col-md-8">

                    <p>
                        Bạn đang có <b>1 sản phẩm</b> trong giỏ hàng
                    </p>

                    <div class="card mb-3 p-3">

                        <div class="d-flex gap-3">
                            <img src="${course.imageUrl}" class="cart-item-img"/>

                            <div class="flex-grow-1">
                                <h6 class="fw-bold mb-1">${course.title}</h6>
                                <c:if test="${not empty state}">
                                    <div class="alert alert-danger py-1 px-2 mt-1">
                                        <p>Bạn đã mua khóa học này rồi</p>
                                    </div>
                                </c:if>
                                <div class="text-muted small mb-1">Full</div>

                                <div class="fw-bold text-danger fs-6">
                                    <c:out value="${course.price}"/>₫
                                </div>

                                <!-- QTY BUTTONS -->
                                <div class="d-flex align-items-center mt-2">
                                    <button class="qty-btn">-</button>
                                    <span class="px-3">1</span>
                                    <button class="qty-btn">+</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- GHI CHÚ ĐƠN HÀNG -->
                    <h6 class="fw-bold">Ghi chú đơn hàng</h6>
                    <textarea name="note" class="form-control note-box mb-3"></textarea>

                    <!-- XUẤT HÓA ĐƠN -->
                    <div class="form-check mb-4">
                        <input class="form-check-input" type="checkbox" id="vatCheck"/>
                        <label class="form-check-label" for="vatCheck">
                            Xuất hóa đơn cho đơn hàng
                        </label>
                    </div>

                </div>

                <!-- RIGHT SIDE: ORDER SUMMARY -->
                <div class="col-md-4">

                    <div class="card p-3">
                        <h5 class="fw-bold">Thông tin đơn hàng</h5>

                        <div class="d-flex justify-content-between mt-3">
                            <div class="fw-bold">Tổng tiền:</div>
                            <div class="fw-bold text-danger fs-5">
                                <c:out value="${course.price}"/>₫
                            </div>
                        </div>

                        <ul class="mt-3 small text-muted">
                            <li>Phí vận chuyển sẽ được tính khi nhận hàng.</li>
                            <li>Đơn hàng tối thiểu 50.000₫.</li>
                        </ul>

                        <a href="${pageContext.request.contextPath}/Payment?courseId=${course.courseId}" 
                           class="btn btn-danger w-100 fw-bold mt-3">
                            THANH TOÁN
                        </a>
                    </div>

                </div>
            </div>
        </div>

    </body>
</html>

