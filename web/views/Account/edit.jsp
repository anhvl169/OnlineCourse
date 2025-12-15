<%-- 
    Document   : edit
    Created on : Dec 11, 2025, 1:19:07 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit info</title>
    </head>
    <body>
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <form action="AccountEdit" method="post">
            <table>
                <tr hidden="true">
                    <td>
                        UserId:
                    </td>
                    <td>
                        <input type="text" name="userId" value="${account.userId}"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        fullName
                    </td>
                    <td>
                        <input type="text" name="fullName" value="${account.fullName}"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        email
                    </td>
                    <td>
                        <input type="text" name="email" value="${account.email}"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        password
                    </td>
                    <td>
                        <input type="text" name="password" value="${account.password}"/>
                    </td>
                </tr>
                <tr>
                    <td>
                        phone
                    </td>
                    <td>
                        <input type="text" name="phone" value="${account.phone}"/>
                    </td>
                </tr>

                <tr>
                    <td>
                        <button type="submit" value="Edit">Edit</button>
                    </td>
                </tr>
            </table>
        </form>

        <table>
            <tr>
                <td>
                    Xóa tài khoản:
                </td>
                <td>
                    <a href="Deactive?id=${account.userId}" onclick="confirmFunc()"/>Delete</a>
                </td>
            </tr>
        </table>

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
    </body>
</html>
