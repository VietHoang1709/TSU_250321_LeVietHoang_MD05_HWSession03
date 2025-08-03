<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 22:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Nhap thong tin sinh vien</title>
</head>
<body>
<h2>Nhập Thông Tin Sinh Viên</h2>
<form action="student" method="post">
    Họ tên: <input type="text" name="name" required><br><br>
    Tuổi: <input type="number" name="age" required><br><br>
    Địa chỉ: <input type="text" name="address" required><br><br>
    <input type="submit" value="Gửi">
</form>
</body>
</html>
