<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lab 5 - Đăng nhập</title>
</head>
<body style="font-family: Arial, sans-serif; margin: 0;">
    <jsp:include page="/views/layout/header.jsp"/>
    <main style="padding: 16px; max-width: 400px;">
        <h2>Đăng nhập</h2>
        <c:if test="${not empty message}">
            <p style="color: ${success ? 'green' : 'red'}; font-weight: bold;">${message}</p>
        </c:if>
        <form action="${pageContext.request.contextPath}/login" method="post" style="display: flex; flex-direction: column; gap: 10px;">
            <label>
                Username:
                <input type="text" name="username" value="${username}" required style="width: 100%; padding: 6px;"/>
            </label>
            <label>
                Password:
                <input type="password" name="password" required style="width: 100%; padding: 6px;"/>
            </label>
            <button type="submit" style="padding: 8px 14px; cursor: pointer;">Đăng nhập</button>
        </form>
    </main>
</body>
</html>
