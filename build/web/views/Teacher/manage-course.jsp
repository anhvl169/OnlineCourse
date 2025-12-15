<%-- 
    Document   : manage-course
    Created on : Dec 12, 2025, 6:25:16 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>        
        
        <div class="mb-3 p-3">
            <a class="btn btn-success btn-md" href="${pageContext.request.contextPath}/CreateCourse">Create new Course</a>
        </div>
        
        <div class="course-search">
            <form action="Teacher-dashboard" method="get">
                <input type="hidden" name="tab" value="courses"/>
                <p><strong>Title</strong> <input type="text" name="cname" value="${cname}"/></p>
                <p>
                    <strong>Category:</strong>             
                    <select name="cateId">
                        <c:forEach var="cate" items="${catelist}">
                            <c:if test="${cate.categoryId == cateId}">
                                <option value="${cate.categoryId}" selected="selected">${cate.categoryName}</option>
                            </c:if>
                            <c:if test="${cate.categoryId != cateId}">
                                <option value="${cate.categoryId}">${cate.categoryName}</option>
                            </c:if>                              
                        </c:forEach>
                    </select>
                </p>
                <input type="submit" value="Search"/>
            </form>
        </div>


        <c:if test="${empty courses}">
            <div class="alert alert-warning text-center">Không có khóa học nào.</div>
        </c:if>

        <c:forEach var="c" items="${courses}">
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
                            <div class="d-flex gap-2">
                                <a href="${pageContext.request.contextPath}/CourseEdit?courseId=${c.courseId}" 
                                   class="btn btn-primary btn-md">
                                    Edit
                                </a>
                                <a href="${pageContext.request.contextPath}/CourseDelete?courseId=${c.courseId}" 
                                   class="btn btn-primary btn-md" onclick="confirmFunc()">
                                    Delete
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <script>
        function confirmFunc() {
            let text = "Delete course ?";
            if (confirm(text) === true) {
                text = "You pressed OK!";
            } else {
                text = "You canceled!";
                event.preventDefault();
            }
            document.getElementById("demo").innerHTML = text;
        }
    </script>
</body>
</html>
