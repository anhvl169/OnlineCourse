<%-- 
    Document   : ErrorNotify
    Created on : Dec 10, 2025, 12:32:00 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Access Denied</title>

        <!-- Tự động chuyển về login.jsp sau 5 giây -->
        <meta http-equiv="refresh" content="5;url=<%= request.getContextPath() %>/login" />

        <style>
            body {
                font-family: Arial, sans-serif;
                text-align: center;
                padding-top: 80px;
            }
            .box {
                display: inline-block;
                border: 1px solid #ccc;
                padding: 25px 40px;
                border-radius: 8px;
                background: #f9f9f9;
            }
            .count {
                font-weight: bold;
                font-size: 22px;
            }
        </style>
    </head>
    <body>

        <div class="box">
            <h2>403 - Bạn cần đăng nhập để thực hiện chức năng này</h2>
            <p><%= request.getAttribute("message") %></p>

            <p>Bạn sẽ được chuyển về trang đăng nhập sau <span id="countdown" class="count">2</span> giây.</p>
        </div>

        <script>
            let time = 2;
            let timer = setInterval(function () {
                time--;
                document.getElementById("countdown").innerText = time;
                if (time <= 0) {
                    clearInterval(timer);
                }
            }, 1000);
        </script>

    </body>
</html>
