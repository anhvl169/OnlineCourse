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
        <div class="mb-1 p-1">
            <a class="btn btn-success btn-md" href="${pageContext.request.contextPath}/CreateAccount">Create new Account</a>
        </div>
        <div class="user-search">
            <form action="Admin-dashboard" method="get">
                <input type="hidden" name="tab" value="accounts"/>
                <p><strong>Title</strong> <input type="text" name="uname" value="${uname}"/></p>
                <p>
                    <strong>Role:</strong>             
                    <select name="roleId">
                        <c:forEach var="r" items="${roleList}">
                            <c:if test="${r.roleId == roleId}">
                                <option value="${r.roleId}" selected="selected">${r.roleName}</option>
                            </c:if>
                            <c:if test="${r.roleId != roleId}">
                                <option value="${r.roleId}">${r.roleName}</option>
                            </c:if>                              
                        </c:forEach>
                    </select>
                </p>
                <input type="submit" value="Search"/>
            </form>
        </div>

        <table class="table table-bordered table-striped mt-3">
            <thead>
                <tr>
                    <th>User ID</th>
                    <th>Họ tên</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Trạng thái</th>
                    <th colspan="3">Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="u" items="${userList}">
                    <tr>
                        <td>${u.userId}</td>
                        <td>${u.fullName}</td>
                        <td>${u.email}</td>
                        <td>${u.role.roleName}</td>
                        <td>
                            <c:choose>
                                <c:when test="${u.status == true}">
                                    <span class="text-success fw-bold">Active</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="text-danger fw-bold">Inactive</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td><a href="EditAccount?id=${u.userId}">Edit</a></td>

                        <c:choose>
                            <c:when test="${u.status == true}">
                                <td>
                                    <a href="Deactive?id=${u.userId}"
                                       onclick="return confirmFunc('Deactivate account ?')"
                                       class="text-warning fw-bold">
                                        Deactivate
                                    </a>
                                </td>
                            </c:when> 
                            <c:otherwise>
                                <td>
                                    <a href="Active?id=${u.userId}"
                                       onclick="return confirmFunc('Deactivate account ?')"
                                       class="text-warning fw-bold">
                                        Activate
                                    </a>
                                </td>
                            </c:otherwise>
                        </c:choose>
                        <td>
                            <a href="DeleteAccount?id=${u.userId}"
                               onclick="return confirmFunc('Delete account ?')"
                               class="text-danger fw-bold">
                                Delete
                            </a>
                        </td>

                    </tr>
                </c:forEach>
                <c:if test="${empty userList}">
                    <tr>
                        <td colspan="5">Không load được tài khoản nào</td>
                    </tr>
                </c:if>                       
                <c:if test="${message eq '1'}">
                    <tr>
                        <c:forEach var="u" items="${userList}">
                            <c:if test="${u.userId == id}">
                                <td colspan="5">tài khoản ${u.fullName} đã mua khóa học không thể xóa</td>
                            </c:if>                            
                        </c:forEach>
                    </tr>
                </c:if>
                <c:if test="${message eq '2'}">
                    <tr>
                        <td colspan="5">tài khoản không thể vô hiệu hóa</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </body>
    <script>
        function confirmFunc(message) {
            return confirm(message);
        }
    </script>
</html>
