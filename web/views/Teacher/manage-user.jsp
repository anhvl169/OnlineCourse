<%-- 
    Document   : manage-user
    Created on : Dec 12, 2025, 6:25:45 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <c:forEach var="c" items="${courses}">
            <h5>${c.title}</h5>

            <c:if test="${empty c.students}">
                <p class="text-muted">Chưa có học sinh</p>
            </c:if>

            <c:if test="${not empty c.students}">
                <table class="table table-sm">
                    <tr>
                        <th>Họ tên</th>
                        <th>Email</th>
                        <th>Enroll Date</th>
                    </tr>
                    <c:forEach var="s" items="${c.students}">
                        <tr>
                            <td>${s.fullName}</td>
                            <td>${s.email}</td>
                            <td>${s.enrollDate}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:if>
        </c:forEach>
    </body>
    <script>
        function confirmFunc() {
            let text = "Delete account ?";
            if (confirm(text) === true) {
                text = "You pressed OK!";
            } else {
                text = "You canceled!";
                event.preventDefault();
            }
            document.getElementById("demo").innerHTML = text;
        }
    </script>
</html>
