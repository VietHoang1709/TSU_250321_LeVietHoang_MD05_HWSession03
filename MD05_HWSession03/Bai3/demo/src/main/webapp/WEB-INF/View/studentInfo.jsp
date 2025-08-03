<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 22:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Model.Student" %>

<%
  Student student = (Student) request.getAttribute("student");
%>

<html>
<head><title>Thông Tin Sinh Viên</title></head>
<body>
<h2>Thông Tin Sinh Viên</h2>
<p><strong>Họ tên:</strong> <%= student.getName() %></p>
<p><strong>Tuổi:</strong> <%= student.getAge() %></p>
<p><strong>Địa chỉ:</strong> <%= student.getAddress() %></p>
</body>
</html>

