<%-- 
    Document   : edit
    Created on : Dec 15, 2025, 1:41:49 AM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>Edit Course</title>
    </head>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <body>
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>

        <form action="CourseEdit" method="post">
            <input type="hidden" name="courseId" value="${course.courseId}" />
            <div>
                <label>Title</label>
                <input type="text" name="title" value="${course.title}" required />
            </div>

            <div>
                <label>Description</label>
                <textarea name="description">${course.description}</textarea>
            </div>

            <div>
                <label>Price</label>
                <input type="number" step="0.01" name="price" value="${course.price}" />
            </div>

            <div>
                <label>Image URL</label>
                <input type="text" name="imageUrl" value="${course.imageUrl}" />
            </div>

            <div>
                <label>Category</label>
                <select name="categoryId">
                    <c:forEach var="cate" items="${catelist}">
                        <c:if test="${cate.categoryId == course.categoryId}">
                            <option value="${cate.categoryId}" selected="selected">${cate.categoryName}</option>
                        </c:if>
                        <c:if test="${cate.categoryId != course.categoryId}">
                            <option value="${cate.categoryId}">${cate.categoryName}</option>
                        </c:if>                              
                    </c:forEach>
                </select>
            </div>

            <div>
                <label>
                    <input type="checkbox" name="status" ${course.status ? "checked" : ""} />
                    Active
                </label>
            </div>

            <button type="submit">Update Course</button>
        </form>
    </body>
</html>
