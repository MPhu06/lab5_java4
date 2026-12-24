<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lab 5 - Trang chủ</title>
</head>
<body style="font-family: Arial, sans-serif; margin: 0;">
    <jsp:include page="/views/layout/header.jsp"/>
    <main style="padding: 16px;">
        <h2>Java 4 - Lab 5</h2>
        <ul>
            <li>Bài 1: <a href="${pageContext.request.contextPath}/login">Đăng nhập &amp; Session</a></li>
            <li>Bài 2: Bộ đếm khách thăm (hiển thị trên header: <strong>${applicationScope.visitors}</strong>)</li>
            <li>Bài 3: <code>AppFilter</code> tự động ghi log vào bảng <code>logs</code> khi đã đăng nhập</li>
            <li>Bài 4: <a href="${pageContext.request.contextPath}/filter-test">Kiểm tra thứ tự Filter1 &rarr; Filter2</a></li>
        </ul>
    </main>
</body>
</html>
