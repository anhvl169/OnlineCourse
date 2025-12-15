<%-- 
    Document   : profile
    Created on : Oct 24, 2025, 11:58:13 AM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Thông tin cá nhân</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            body {
                background-color: #f5f6fa;
                font-family: 'Segoe UI', sans-serif;
            }
            .profile-header {
                position: relative;
                background: url('https://wallpapercave.com/wp/wp7488391.jpg') no-repeat center/cover;
                height: 200px;
                border-radius: 15px 15px 0 0;
            }
            .profile-avatar {
                position: absolute;
                bottom: -50px;
                left: 40px;
                width: 100px;
                height: 100px;
                border-radius: 50%;
                border: 4px solid white;
                background-color: white;
                margin-bottom: 30px;
            }
            .profile-card {
                margin-top: 80px;
                border-radius: 15px;
                box-shadow: 0 0 10px rgba(0,0,0,0.1);
                background: white;
            }
            .profile-info {
                margin-top: 20px;
                padding: 20px;
            }
            .section-title {
                font-weight: 600;
                font-size: 18px;
                border-bottom: 2px solid #007bff;
                margin-bottom: 10px;
            }
        </style>
    </head>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <body>
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <div class="container mt-4 mb-5">
            <div class="profile-card">
                <!-- Header -->
                <div class="profile-header">
                    <img src="https://cdn-icons-png.flaticon.com/512/9131/9131529.png" class="profile-avatar" alt="Avatar">
                </div>

                <!-- Account Info -->
                <div class="profile-info">
                    <h4>${account.fullName}</h4>
                    <p><strong>Tên đăng nhập:</strong> ${account.email}</p>
                    <p><strong>Loại tài khoản:</strong> ${account.role.roleName}</p>
                    <p>
                        <strong>Trạng thái:</strong> 
                        <c:choose>
                            <c:when test="${account.status eq 'true'}">
                                Đang hoạt động
                            </c:when>
                            <c:when test="${account.status eq 'false'}">
                                Ngừng hoạt động
                            </c:when>
                        </c:choose>
                    </p>
                </div>

                <hr>
                <div class="profile-info">
                    <ul class="nav nav-tabs" id="profileTabs" role="tablist">
                        <li class="nav-item" role="presentation">
                            <button class="nav-link active" id="info-tab" data-bs-toggle="tab" data-bs-target="#info" type="button" role="tab">Thông tin</button>
                        </li>
                        <li class="nav-item" role="presentation">
                            <button class="nav-link" id="courses-tab" data-bs-toggle="tab" data-bs-target="#courses" type="button" role="tab">
                                Khóa học đã đăng ký
                            </button>
                        </li>                        
                        <li class="nav-item" role="presentation">
                            <button class="nav-link" id="payment-tab" data-bs-toggle="tab" data-bs-target="#payment" type="button" role="tab">Payment</button>
                        </li>
                    </ul>

                    <div class="tab-content mt-3" id="profileTabsContent">
                        <!-- Tab 1: Thông tin -->
                        <div class="tab-pane fade show active" id="info" role="tabpanel">
                            <div class="section-title">Thông tin chi tiết</div>

                            <p><strong>Họ và tên:</strong> ${account.fullName}</p>
                            <p><strong>Email:</strong> ${account.email}</p>
                            <p>
                                <strong>Password:</strong>
                                <span id="myDIV">********</span>
                                <button type="button" onclick="togglePassword()">Show</button>
                            </p>                      
                            <div class="text-center p-3">
                                <a href="${pageContext.request.contextPath}/AccountEdit?userId=${account.userId}" class="btn btn-success">Thay đổi thông tin</a>
                            </div>

                        </div>

                        <!-- Tab 2: Lịch sử sự kiện -->
                        <div class="tab-pane fade" id="courses" role="tabpanel">
                            <div class="section-title">Khóa học đã đăng ký</div>

                            <c:if test="${empty enrolledCourses}">
                                <div class="alert alert-warning text-center">Bạn chưa đăng ký khóa học nào.</div>
                            </c:if>

                            <c:forEach var="c" items="${enrolledCourses}">
                                <div class="card mb-3 p-3 shadow-sm">
                                    <div class="d-flex">
                                        <img src="${c.imageUrl}" style="width:120px; height:90px; object-fit:cover; border-radius:8px;">

                                        <div class="ms-3 flex-grow-1">
                                            <h6 class="fw-bold mb-1">${c.title}</h6>
                                            <c:forEach var="cate" items="${catelist}">
                                                <c:if test="${c.categoryId == cate.categoryId}">
                                                    <p class="text-muted small mb-1">${cate.categoryName}</p>
                                                </c:if>
                                            </c:forEach>


                                            <div class="d-flex justify-content-between align-items-center">
                                                <span class="fw-bold text-danger">
                                                    <fmt:formatNumber value="${c.price}" type="currency" currencySymbol="₫"/>
                                                </span>

                                                <a href="${pageContext.request.contextPath}/CourseDetail?courseId=${c.courseId}" 
                                                   class="btn btn-primary btn-sm">
                                                    Vào học
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>

                        <!-- Tab 3: Hóa đơn -->
                        <div class="tab-pane fade" id="invoices" role="tabpanel">
                            <div class="section-title">Hóa đơn</div>
                            <table class="table table-striped">
                                <thead>
                                    <tr>
                                        <th>InvoiceID</th>
                                        <th>ContractID</th>
                                        <th>Contract File</th>
                                        <th>Title</th>
                                        <th>IssueDate</th>
                                        <th>DueDate</th>                               
                                        <th>Chi phí</th>
                                        <th>Trạng thái</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="i" items="${invoices}">
                                        <tr>
                                            <td>${i.invoiceID}</td>
                                            <td>${i.contractID}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/contract/detail?id=${i.contractID}" class="text-decoration-none text-primary">
                                                    ${i.contractFile}
                                                </a>
                                            </td>
                                            <td>${i.eventTitle}</td>
                                            <td>${i.issueDate}</td>
                                            <td>${i.dueDate}</td>
                                            <td><fmt:formatNumber value="${i.totalAmount + 0}" type="currency" currencySymbol="₫" groupingUsed="true"/></td>
                                            <td>${i.status}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>

                <div class="text-end p-3">
                    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">← Trở về</a>
                </div>
            </div>
        </div>

        <script>
            const realPassword = "${account.password}";
            let isShown = false;

            function togglePassword() {
                const display = document.getElementById("myDIV");
                const btn = event.target;

                if (isShown) {
                    display.textContent = "********";
                    btn.textContent = "Show";
                } else {
                    display.textContent = realPassword;
                    btn.textContent = "Hide";
                }

                isShown = !isShown;
            }
        </script>
    </body>
</html>
