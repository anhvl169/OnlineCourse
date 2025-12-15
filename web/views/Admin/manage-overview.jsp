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
        <title>Overview</title>
    </head>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <body>
        <div class="row">
            <div class="col">
                <h5>Total Users</h5>
                <p>${totalUsers}</p>
            </div>
            <div class="col">
                <h5>Total Courses</h5>
                <p>${totalCourses}</p>
            </div>
            <div class="col">
                <h5>Revenue (Month ${month}/${year})</h5>
                <p>$${monthlyRevenue}</p>
            </div>
            <div class="col">
                <h5>Revenue (Year ${year})</h5>
                <p>$${yearlyRevenue}</p>
            </div>
        </div>
      
        <div class="card mt-4">
            <div class="card-body">
                <h5 class="card-title">Trending Courses</h5>
                <canvas id="courseChart" height="120"></canvas>
            </div>
        </div>

        <div class="card mt-4">
            <div class="card-body">
                <h5 class="card-title">Revenue by Month (${year})</h5>
                <canvas id="revenueChart" height="100"></canvas>
            </div>
        </div>

        <script>
            const revenueData = [
            <c:forEach var="entry" items="${monthlyRevenueMap}">
                ${entry.value},
            </c:forEach>
            ];
        </script>

        <script>
            const ctx = document.getElementById('revenueChart').getContext('2d');

            new Chart(ctx, {
                type: 'line',
                data: {
                    labels: [
                        'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun',
                        'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'
                    ],
                    datasets: [{
                            label: 'Revenue',
                            data: revenueData,
                            fill: false,
                            tension: 0.3
                        }]
                },
                options: {
                    responsive: true,
                    plugins: {
                        legend: {
                            display: true
                        }
                    },
                    scales: {
                        y: {
                            beginAtZero: true
                        }
                    }
                }
            });
        </script>

        <script>
            const courseLabels = [
            <c:forEach var="c" items="${trendingCourses}">
                "${c.title}",
            </c:forEach>
            ];

            const courseData = [
            <c:forEach var="c" items="${trendingCourses}">
                ${c.price},
            </c:forEach>
            ];
        </script>
        <script>
            const ctx2 = document.getElementById('courseChart').getContext('2d');

            new Chart(ctx2, {
                type: 'bar',
                data: {
                    labels: courseLabels,
                    datasets: [{
                            label: 'Course Price',
                            data: courseData
                        }]
                },
                options: {
                    indexAxis: 'y',
                    responsive: true,
                    scales: {
                        x: {
                            beginAtZero: true
                        }
                    }
                }
            });
        </script>
    </body>
</html>
