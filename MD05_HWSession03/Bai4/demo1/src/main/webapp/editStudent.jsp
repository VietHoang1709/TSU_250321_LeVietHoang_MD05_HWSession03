<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 22:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Model.Student" %>
<%
  Student s = (Student) request.getAttribute("student");
  int index = (Integer) request.getAttribute("index");
%>
<html>
<head>
  <title>Sửa thông tin sinh viên</title>
</head>
<body>
<h2>Sửa thông tin</h2>
<form action="update" method="post">
  <input type="hidden" name="index" value="<%= index %>"/>
  Tên: <input type="text" name="name" value="<%= s.getName() %>"/><br/>
  Tuổi: <input type="number" name="age" value="<%= s.getAge() %>"/><br/>
  Địa chỉ: <input type="text" name="address" value="<%= s.getAddress() %>"/><br/>
  <input type="submit" value="Cập nhật"/>
</form>
</body>
</html>

