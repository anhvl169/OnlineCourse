<%-- 
    Document   : detail
    Created on : Dec 10, 2025, 1:36:48 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Chi tiết khóa học</title>

        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>

        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    </head>

    <body>


        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>

        <div class="container my-5">
            <c:choose>
                <c:when test="${course != null}">

                    <div class="row">

                        <!-- Ảnh khóa học -->
                        <div class="col-md-5">
                            <img src="${course.imageUrl}" 
                                 class="img-fluid rounded shadow" 
                                 alt="Course Image">
                        </div>

                        <!-- Thông tin khóa học -->
                        <div class="col-md-7">

                            <h2>${course.title}</h2>

                            <p class="text-muted">
                                Ngày tạo: 
                                <c:out value="${course.createdDate}"/>
                            </p>

                            <h4 class="text-danger fw-bold">
                                Giá: ${course.price} VNĐ
                            </h4>

                            <p class="mt-3">
                                ${course.description}
                            </p>

                            <p>
                                Trạng thái: 
                                <c:choose>
                                    <c:when test="${course.status}">
                                        <span class="badge bg-success">Đang bán</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Đã ẩn</span>
                                    </c:otherwise>
                                </c:choose>
                            </p>

                            <p>
                                Giáo viên:
                                <c:forEach var="a" items="${author}">
                                    <c:if test="${a.userId == course.authorId}">
                                        <c:out value="${a.fullName}"/>
                                    </c:if>
                                </c:forEach>

                            </p>

                            <p>
                                Danh mục:
                                <c:forEach var="cate" items="${catelist}">
                                    <c:if test="${cate.categoryId == course.categoryId}">
                                        <c:out value="${cate.categoryName}"/>
                                    </c:if>
                                </c:forEach>
                            </p>


                            <!-- CTA Buttons -->                                                
                            <div class="mt-4">
                                <!-- flag check enrolled course --> 
                                <c:set var="isEnrolled" value="false" />

                                <c:forEach var="encourse" items="${enrolledCourses}">
                                    <c:if test="${encourse.courseId == course.courseId}">
                                        <c:set var="isEnrolled" value="true" />
                                    </c:if>
                                </c:forEach>

                                <c:choose>
                                    <c:when test="${isEnrolled}">
                                        <!-- Đã mua: không cho click -->
                                        <a class="btn btn-warning px-4 disabled" tabindex="-1" aria-disabled="true">
                                            Đã mua
                                        </a>
                                    </c:when>
                                    <c:when test="${!course.status}">
                                        <!-- Đã mua: không cho click -->
                                        <a class="btn btn-warning px-4 disabled" tabindex="-1" aria-disabled="true">
                                            Chưa bán
                                        </a>
                                    </c:when>
                                    <c:otherwise>
                                        <!-- Chưa mua -->
                                        <a href="${pageContext.request.contextPath}/CourseOrder?courseId=${course.courseId}" 
                                           class="btn btn-warning px-4">
                                            Mua ngay
                                        </a>
                                    </c:otherwise>
                                </c:choose>

                                <a href="${pageContext.request.contextPath}/CourseList" class="btn btn-outline-secondary px-4">Quay lại</a>
                            </div>
                        </div>
                    </div>

                </c:when>

                <c:otherwise>
                    <h3 class="text-danger text-center">Không tìm thấy khóa học.</h3>
                </c:otherwise>
            </c:choose>

            <c:choose>

                <c:when test="${isEnrolled}">
                    <div class="course-content mt-4">
                        <h3 class="text-dark mb-3">Nội dung bài học</h3>

                        <div class="card mb-3 bg-light text-dark">
                            <div class="card-header fw-bold">
                                Phần 1: Hướng dẫn cách học tập hiệu quả
                            </div>
                            <ul class="list-group list-group-flush">
                                <li class="list-group-item bg-light text-dark">
                                    Buổi 0 – Hướng dẫn cách học tập hiệu quả
                                </li>
                                <li class="list-group-item bg-light text-dark">
                                    [Bắt buộc đọc] – Link nhóm Hỏi đáp và tài liệu
                                </li>
                            </ul>
                        </div>

                        <div class="card mb-3 bg-light text-dark">
                            <div class="card-header fw-bold">
                                Phần 2: Bộ record môn kì FA24 (Chú ý xem từ phần 3 trở đi, phần này chỉ tham khảo)
                            </div>
                            <ul class="list-group list-group-flush">
                                <li class="list-group-item bg-light text-dark">Bài 1 – Cách làm câu Q1</li>
                                <li class="list-group-item bg-light text-dark">Bài 2 – Functional – Non Functional và User Story</li>
                                <li class="list-group-item bg-light text-dark">Bài 3 – Hướng dẫn làm câu Map Story</li>
                                <li class="list-group-item bg-light text-dark">Bài 4 – Làm thử đề RE SU24</li>
                            </ul>
                        </div>

                        <div class="card mb-3 bg-light text-dark">
                            <div class="card-header fw-bold">
                                Phần 3: Giới thiệu quy trình làm phần mềm (SP25)
                            </div>
                            <ul class="list-group list-group-flush">
                                <li class="list-group-item bg-light text-dark">Tài liệu #1 – Template Q2 Bắt Buộc Học Thuộc</li>
                                <li class="list-group-item bg-light text-dark">Tài liệu #2 – Template Q1 Bắt Buộc Học Thuộc</li>
                                <li class="list-group-item bg-light text-dark">Tài liệu #3 – Note một số câu Final Exam hay nhầm lẫn</li>
                                <li class="list-group-item bg-light text-dark">Tài liệu #4 – Source Quizlet</li>
                                <li class="list-group-item bg-light text-dark">Tài liệu #5 – Template Q5 Bắt Buộc Học Thuộc (Đã cập nhật cho kì SU25)</li>
                                <li class="list-group-item bg-light text-dark">Tài liệu tham khảo – Full Lý Thuyết Buổi 1</li>
                                <li class="list-group-item bg-light text-dark">Buổi 1 – Quy trình phát triển phần mềm và làm thử câu Q1</li>
                            </ul>
                        </div>

                        <div class="card mb-3 bg-light text-dark">
                            <div class="card-header fw-bold">
                                Phần 4: User Story – Story Map (SP25)
                            </div>
                            <ul class="list-group list-group-flush">
                                <li class="list-group-item bg-light text-dark">Buổi 2 – User Story & Story Map</li>
                                <li class="list-group-item bg-light text-dark">Buổi 3 – Thực hành làm Story Map</li>
                            </ul>
                        </div>

                    </div>
                </c:when>
                <c:otherwise>

                </c:otherwise>
            </c:choose>
        </div>

    </body>
</html>
