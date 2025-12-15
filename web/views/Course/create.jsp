<%-- 
    Document   : edit
    Created on : Dec 15, 2025, 1:41:49 AM
    Author     : vulea
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Create Course</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">

        <div class="mb-4">
            <jsp:include page="../header.jsp"/>
        </div>

        <div class="container">
            <div class="row justify-content-center">
                <div class="col-lg-8">

                    <div class="card shadow-sm">
                        <div class="card-header fw-bold">
                            Create / Edit Course
                        </div>

                        <div class="card-body">
                            <form action="CreateCourse" method="post">
                                <input type="hidden" name="authorId" value="${account.userId}" />

                                <!-- Title -->
                                <div class="mb-3">
                                    <label class="form-label">Title</label>
                                    <input type="text"
                                           class="form-control"
                                           name="title"
                                           value="${course.title}"
                                           required>
                                </div>

                                <!-- Description -->
                                <div class="mb-3">
                                    <label class="form-label">Description</label>
                                    <textarea class="form-control"
                                              name="description"
                                              rows="4">${course.description}</textarea>
                                </div>

                                <!-- Price & Category -->
                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">Price (VND)</label>
                                        <input type="number"
                                               step="0.01"
                                               class="form-control"
                                               name="price"
                                               value="${course.price}">
                                    </div>

                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">Category</label>
                                        <select class="form-select" name="categoryId">
                                            <c:forEach var="cate" items="${catelist}">
                                                <option value="${cate.categoryId}"
                                                        <c:if test="${cate.categoryId == course.categoryId}">
                                                            selected
                                                        </c:if>>
                                                    ${cate.categoryName}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </div>

                                <!-- Image -->
                                <div class="mb-3">
                                    <label class="form-label">Image URL</label>
                                    <input type="text"
                                           class="form-control"
                                           name="imageUrl"
                                           value="${course.imageUrl}">
                                </div>

                                <!-- Status -->
                                <div class="form-check mb-4">
                                    <input class="form-check-input"
                                           type="checkbox"
                                           name="status"
                                           id="status"
                                           <c:if test="${course.status}">checked</c:if>>
                                    <label class="form-check-label" for="status">
                                        Active
                                    </label>
                                </div>

                                <!-- Actions -->
                                <div class="d-flex justify-content-end gap-2">
                                    <a href="Teacher-dashboard?tab=courses"
                                       class="btn btn-outline-secondary">
                                        Cancel
                                    </a>
                                    <button type="submit" class="btn btn-primary">
                                        Save Course
                                    </button>
                                </div>
                            </form>
                        </div>

                    </div>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>


