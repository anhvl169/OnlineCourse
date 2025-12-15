<%-- 
    Document   : CourseList
    Created on : Dec 10, 2025, 12:36:52 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Danh sách khóa học</title>

        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 20px;
            }
            .course-container {
                display: grid;
                grid-template-columns: repeat(3, 1fr);
                gap: 20px;
            }
            .course-card {
                border: 1px solid #ccc;
                border-radius: 8px;
                padding: 15px;
                background: #f9f9f9;
                transition: box-shadow 0.3s;
            }
            .course-card:hover {
                box-shadow: 0 0 8px rgba(0, 0, 0, 0.25);
            }
            .course-img {
                width: 100%;
                height: 160px;
                object-fit: cover;
                border-radius: 6px;
            }
            .title {
                font-size: 18px;
                font-weight: bold;
                margin-top: 10px;
            }
            .price {
                color: #c0392b;
                font-weight: bold;
                margin-top: 5px;
            }
            .status-active {
                color: green;
                font-weight: bold;
            }
            .status-hidden {
                color: red;
                font-weight: bold;
            }
            .course-search {
                background: #fff;
                padding: 20px;
                border-radius: 10px;
                box-shadow: 0 2px 8px rgba(0,0,0,0.08);
                max-width: 450px;
                margin-bottom: 20px;
            }

            .course-search form p {
                margin-bottom: 12px;
                font-size: 14px;
            }

            .course-search strong {
                display: inline-block;
                width: 100px;
            }

            .course-search input[type="text"],
            .course-search select {
                width: calc(100% - 110px);
                padding: 6px 10px;
                border: 1px solid #ddd;
                border-radius: 6px;
                font-size: 14px;
            }

            .course-search input[type="text"]:focus,
            .course-search select:focus {
                border-color: #007bff;
                outline: none;
            }

            .course-search input[type="submit"] {
                width: 100%;
                padding: 10px;
                background: #007bff;
                color: white;
                border: none;
                border-radius: 6px;
                cursor: pointer;
                font-weight: bold;
            }

            .course-search input[type="submit"]:hover {
                background: #0056b3;
            }
        </style>

    </head>
    <body>



        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>

        <div class="course-search">
            <form action="CourseList" method="get">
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

        <div class="course-container">


            <c:forEach var="c" items="${courselist}">
                <div class="course-card">

                    <img src="${c.imageUrl}" alt="Course Image" class="course-img"/>

                    <div class="title">${c.title}</div>

                    <p>${c.description}</p>

                    <div class="price">
                        Giá: ${c.price} VNĐ
                    </div>

                    <div>
                        Ngày tạo: 
                        <c:out value="${c.createdDate}"/>
                    </div>

                    <div>
                        Trạng thái:
                        <c:choose>
                            <c:when test="${c.status == true}">
                                <span class="status-active">Đang bán</span>
                            </c:when>
                            <c:otherwise>
                                <span class="status-hidden">Đã ẩn</span>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <br>
                    <a href="CourseDetail?courseId=${c.courseId}">Xem chi tiết</a>

                </div>
            </c:forEach>

        </div>

    </body>
</html>
