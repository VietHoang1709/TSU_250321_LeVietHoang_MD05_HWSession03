<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 22:13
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
  Họ tên: <input type="text" name="name" value="<%= request.getAttribute("name") != null ? request.getAttribute("name") : "" %>"/><br>
  <span style="color:red;"><%= request.getAttribute("nameError") != null ? request.getAttribute("nameError") : "" %></span><br>

  Tuổi: <input type="text" name="age" value="<%= request.getAttribute("age") != null ? request.getAttribute("age") : "" %>"/><br>
  <span style="color:red;"><%= request.getAttribute("ageError") != null ? request.getAttribute("ageError") : "" %></span><br>

  Địa chỉ: <input type="text" name="address" value="<%= request.getAttribute("address") != null ? request.getAttribute("address") : "" %>"/><br>
  <span style="color:red;"><%= request.getAttribute("addressError") != null ? request.getAttribute("addressError") : "" %></span><br>

  <input type="submit" value="Gửi"/>
</form>
</body>
</html>
