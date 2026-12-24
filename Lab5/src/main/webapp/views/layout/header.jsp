<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<header style="padding: 12px; background: #f3f4f6; border-bottom: 1px solid #d1d5db; margin-bottom: 16px; display: flex; justify-content: space-between; align-items: center;">
    <nav style="display: flex; gap: 16px;">
        <a href="${pageContext.request.contextPath}/">Trang chủ</a>
        <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
        <a href="${pageContext.request.contextPath}/filter-test">Test Filter1 &amp; Filter2</a>
    </nav>
    <div style="display: flex; gap: 16px; align-items: center;">
        <span>Lượt khách: <strong>${applicationScope.visitors}</strong></span>
        <c:choose>
            <c:when test="${!empty sessionScope.user}">
                <span>Xin chào: <strong>${sessionScope.user.fullname}</strong></span>
                <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
            </c:when>
            <c:otherwise>
                <span>Chưa đăng nhập</span>
            </c:otherwise>
        </c:choose>
    </div>
</header>
