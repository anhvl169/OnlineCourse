<%-- 
    Document   : editAccount
    Created on : Dec 14, 2025, 11:19:01 PM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>

<html>
    <head>
        <title>Create User</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <body>
        <div style="margin-bottom: 30px">
            <jsp:include page="../header.jsp"/>
        </div>
        <div class="container mt-4">
            <h3>Edit Account</h3>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <form method="post" action="CreateAccount">

                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" name="fullName" class="form-control"
                           value="${user.fullName}" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control"
                           value="${user.email}" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Phone</label>
                    <input type="text" name="phone" class="form-control"
                           value="${user.phone}">
                </div>
                <c:if test="${account.role.roleName eq 'Admin'}">
                    <div class="mb-3">
                        <label class="form-label">Role</label>
                        <select name="roleId" class="form-select" required>
                            <c:forEach var="r" items="${roleList}">
                                <option value="${r.roleId}"
                                        ${r.roleId == user.role.roleId ? "selected" : ""}>
                                    ${r.roleName}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </c:if>


                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">Create</button>
                    <a href="${pageContext.request.contextPath}/Admin-dashboard?tab=accounts" class="btn btn-secondary">Cancel</a>
                </div>


            </form>
        </div>
    </body>
</html>

