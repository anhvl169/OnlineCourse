<%-- 
    Document   : manage-overview
    Created on : Dec 12, 2025, 6:55:06 PM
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
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <body>
        <h3>Doanh thu theo khóa học</h3>
        <table class="table table-bordered">
            <tr>
                <th>Khóa học</th>
                <th>Số học sinh</th>
                <th>Doanh thu</th>
            </tr>
            <c:forEach var="c" items="${courseRevenues}">
                <tr>
                    <td>${c.title}</td>
                    <td>${c.totalStudents}</td>
                    <td>${c.revenue} VND</td>
                </tr>
            </c:forEach>
        </table>
        <div class="card mb-4">
            <div class="card-header fw-bold">
                Doanh thu theo khóa học
            </div>
            <div class="card-body">
                <div style="height:260px; width:100%;">
                    <canvas id="courseRevenueChart"></canvas>
                </div>
            </div>
        </div>

        <div class="card mb-4">
            <div class="card-header fw-bold">
                Doanh thu theo tháng (${year})
            </div>
            <div class="card-body">
                <canvas id="monthlyRevenueChart" height="120"></canvas>
            </div>
        </div>

    </body>
    <script>
        const monthlyRevenueData = [
        <c:forEach var="entry" items="${monthlyRevenue}">
            ${entry.value},
        </c:forEach>
        ];
    </script>
    <script>
        const ctxMonth = document
                .getElementById('monthlyRevenueChart')
                .getContext('2d');

        new Chart(ctxMonth, {
            type: 'bar',
            data: {
                labels: [
                    'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun',
                    'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'
                ],
                datasets: [{
                        label: 'Doanh thu (VND)',
                        data: monthlyRevenueData,
                        borderWidth: 1
                    }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {display: true}
                },
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });
    </script>

    <!-- Khoa hoc -->
    <script>
        const courseLabels = [
        <c:forEach var="c" items="${courseRevenues}">
            "${c.title}",
        </c:forEach>
        ];

        const courseRevenueData = [
        <c:forEach var="c" items="${courseRevenues}">
            ${c.revenue},
        </c:forEach>
        ];
    </script>
    <script>
        const ctxCourse = document
                .getElementById('courseRevenueChart')
                .getContext('2d');

        new Chart(ctxCourse, {
            type: 'pie',
            data: {
                labels: courseLabels,
                datasets: [{
                        data: courseRevenueData
                    }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: {
                        position: 'right'
                    }
                }
            }
        });
    </script>

</html>
