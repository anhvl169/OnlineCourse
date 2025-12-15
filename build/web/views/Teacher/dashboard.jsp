<%-- 
    Document   : dashboard
    Created on : Dec 12, 2025, 6:05:59 PM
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
        <title>JSP Page</title>
        <style>
            .dashboard-tabs {
                display: flex;
                border-bottom: 2px solid #ddd;
                background: #f9f9f9;
                width: 100%;
                padding: 0;
                margin: 20px 0;
            }

            .dashboard-tab-item {
                list-style: none;
                padding: 14px 22px;
                cursor: pointer;
                font-weight: 600;
                border-bottom: 3px solid transparent;
                transition: 0.2s;
            }

            .dashboard-tab-item a {
                text-decoration: none;
                color: #333;
            }

            .dashboard-tab-item:hover {
                background: #eee;
            }

            .dashboard-tab-item.active {
                border-bottom-color: #007bff;
                background: #eef5ff;
            }
        </style>
    </head>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <body>
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <h3>Xin chào ${account.fullName}</h3>
        <ul class="nav nav-tabs">

            <li class="nav-item">
                <a class="nav-link ${activeTab == 'overview' ? 'active' : ''}"
                   href="Teacher-dashboard?tab=overview">Tổng quan</a>
            </li>

            <li class="nav-item">
                <a class="nav-link ${activeTab == 'courses' ? 'active' : ''}"
                   href="Teacher-dashboard?tab=courses">Quản lý khóa học</a>
            </li>

            <li class="nav-item">
                <a class="nav-link ${activeTab == 'accounts' ? 'active' : ''}"
                   href="Teacher-dashboard?tab=accounts">Học sinh của khóa học</a>
            </li>
        </ul>

        <div class="p-3 border border-top-0">

            <c:if test="${activeTab == 'overview'}">
                <h3>Tổng quan</h3>
                <jsp:include page="manage-overview.jsp"/>
            </c:if>

            <c:if test="${activeTab == 'courses'}">
                <jsp:include page="manage-course.jsp"/>
            </c:if>

            <c:if test="${activeTab == 'accounts'}">
                <jsp:include page="manage-user.jsp"/>
            </c:if>

        </div>

    </body>

</html>
