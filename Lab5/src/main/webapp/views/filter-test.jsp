<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lab 5 - Filter1 &amp; Filter2</title>
</head>
<body style="font-family: Arial, sans-serif; margin: 0;">
    <jsp:include page="/views/layout/header.jsp"/>
    <main style="padding: 16px;">
        <h2>Kiểm tra Filter1 &rarr; Filter2</h2>
        <p>Giá trị attribute <code>hello</code> do <code>Filter1</code> đặt: <strong>${requestScope.hello}</strong></p>
        <p><em>Kiểm tra console Tomcat để xem output do <code>Filter2</code> in ra.</em></p>
    </main>
</body>
</html>
